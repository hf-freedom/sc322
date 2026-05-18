<template>
  <div class="page-container">
    <div class="page-header">
      <h2>巡检任务</h2>
      <el-button type="warning" @click="checkTimeout">
        <el-icon><Timer /></el-icon>
        检查超时任务
      </el-button>
    </div>

    <el-card>
      <el-table :data="tasks" border>
        <el-table-column prop="routeName" label="巡检路线">
          <template #default="{ row }">
            {{ getRouteName(row.routeId) }}
          </template>
        </el-table-column>
        <el-table-column prop="inspectorName" label="巡检员" width="100" />
        <el-table-column prop="status.description" label="状态" width="120">
          <template #default="{ row }">
            <el-tag :type="getStatusTagType(row.status)">{{ row.status?.description }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="assignTime" label="分配时间" width="180" />
        <el-table-column prop="startTime" label="开始时间" width="180" />
        <el-table-column prop="deadline" label="截止时间" width="180" />
        <el-table-column prop="completeTime" label="完成时间" width="180" />
        <el-table-column prop="escalated" label="是否升级" width="100">
          <template #default="{ row }">
            <el-tag v-if="row.escalated" type="danger">已升级</el-tag>
            <el-tag v-else type="success">正常</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="280">
          <template #default="{ row }">
            <el-button size="small" type="primary" v-if="row.status === 'ASSIGNED'" @click="startTask(row)">开始</el-button>
            <el-button size="small" type="success" v-if="row.status === 'IN_PROGRESS'" @click="completeTask(row)">完成</el-button>
            <el-button size="small" type="warning" v-if="!row.escalated && (row.status === 'ASSIGNED' || row.status === 'IN_PROGRESS')" @click="escalateTask(row)">升级</el-button>
            <el-button size="small" type="danger" @click="deleteTask(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog v-model="completeDialogVisible" title="完成任务" width="500px">
      <el-form label-width="100px">
        <el-form-item label="检查结果">
          <el-input v-model="checkResult" type="textarea" :rows="4" placeholder="请输入检查结果..." />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="completeDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="confirmComplete">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getTasks, startTask as startTaskApi, completeTask as completeTaskApi, escalateTask as escalateTaskApi, checkTimeoutTasks, deleteTask as delTask } from '../api/task'
import { getRoutes } from '../api/route'

const tasks = ref([])
const routes = ref([])
const completeDialogVisible = ref(false)
const selectedTask = ref(null)
const checkResult = ref('')

const loadData = async () => {
  tasks.value = await getTasks()
  routes.value = await getRoutes()
}

const getRouteName = (routeId) => {
  const route = routes.value.find(r => r.id === routeId)
  return route ? route.name : ''
}

const getStatusTagType = (status) => {
  const types = { 
    'PENDING': 'info', 'ASSIGNED': 'warning', 'IN_PROGRESS': 'primary', 
    'COMPLETED': 'success', 'TIMEOUT': 'danger', 'ESCALATED': 'danger' 
  }
  return types[status] || 'info'
}

const startTask = async (row) => {
  await startTaskApi(row.id)
  ElMessage.success('任务已开始')
  loadData()
}

const completeTask = (row) => {
  selectedTask.value = row
  checkResult.value = ''
  completeDialogVisible.value = true
}

const confirmComplete = async () => {
  if (!checkResult.value.trim()) {
    ElMessage.warning('请输入检查结果')
    return
  }
  await completeTaskApi(selectedTask.value.id, checkResult.value)
  ElMessage.success('任务已完成')
  completeDialogVisible.value = false
  loadData()
}

const escalateTask = async (row) => {
  await ElMessageBox.prompt('请输入升级原因', '升级任务')
    .then(async ({ value }) => {
      await escalateTaskApi(row.id, value)
      ElMessage.success('任务已升级给安全主管')
      loadData()
    })
}

const checkTimeout = async () => {
  const timeoutTasks = await checkTimeoutTasks()
  if (timeoutTasks && timeoutTasks.length > 0) {
    ElMessage.warning(`发现 ${timeoutTasks.length} 个超时任务，已自动升级`)
  } else {
    ElMessage.success('没有超时任务')
  }
  loadData()
}

const deleteTask = async (row) => {
  await ElMessageBox.confirm('确定删除此任务？', '提示')
    .then(async () => {
      await delTask(row.id)
      ElMessage.success('删除成功')
      loadData()
    })
}

onMounted(() => {
  loadData()
})
</script>
