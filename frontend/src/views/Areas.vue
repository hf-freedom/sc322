<template>
  <div class="page-container">
    <div class="page-header">
      <h2>区域管理</h2>
      <el-button type="primary" @click="showAddDialog">
        <el-icon><Plus /></el-icon>
        新增区域
      </el-button>
    </div>

    <el-card>
      <el-table :data="areas" border>
        <el-table-column prop="name" label="区域名称" />
        <el-table-column prop="location" label="位置" />
        <el-table-column prop="riskLevel.description" label="风险等级" width="120">
          <template #default="{ row }">
            <el-tag :type="getRiskTagType(row.riskLevel)">{{ row.riskLevel?.description }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="status.description" label="状态" width="120">
          <template #default="{ row }">
            <el-tag :type="getStatusTagType(row.status)">{{ row.status?.description }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="description" label="描述" show-overflow-tooltip />
        <el-table-column prop="inspectionFrequency" label="巡检频率" width="100" />
        <el-table-column prop="consecutiveDangerCount" label="连续隐患" width="100" />
        <el-table-column label="操作" width="280">
          <template #default="{ row }">
            <el-button size="small" @click="editArea(row)">编辑</el-button>
            <el-button size="small" type="warning" v-if="row.status === 'NORMAL'" @click="lockArea(row)">锁定</el-button>
            <el-button size="small" type="danger" v-if="row.status === 'NORMAL'" @click="suspendArea(row)">停工</el-button>
            <el-button size="small" type="success" v-if="row.status !== 'NORMAL'" @click="unlockArea(row)">解锁</el-button>
            <el-button size="small" type="danger" @click="deleteArea(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑区域' : '新增区域'" width="500px">
      <el-form :model="form" label-width="100px">
        <el-form-item label="区域名称">
          <el-input v-model="form.name" />
        </el-form-item>
        <el-form-item label="位置">
          <el-input v-model="form.location" />
        </el-form-item>
        <el-form-item label="风险等级">
          <el-select v-model="form.riskLevel" style="width: 100%">
            <el-option label="低风险" value="LOW" />
            <el-option label="中风险" value="MEDIUM" />
            <el-option label="高风险" value="HIGH" />
            <el-option label="严重风险" value="SEVERE" />
          </el-select>
        </el-form-item>
        <el-form-item label="描述">
          <el-input v-model="form.description" type="textarea" />
        </el-form-item>
        <el-form-item label="巡检频率">
          <el-input-number v-model="form.inspectionFrequency" :min="1" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="saveArea">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getAreas, createArea, updateArea, lockArea as lockAreaApi, suspendArea as suspendAreaApi, unlockArea as unlockAreaApi, deleteArea as delArea } from '../api/area'

const areas = ref([])
const dialogVisible = ref(false)
const isEdit = ref(false)
const form = reactive({
  id: '',
  name: '',
  location: '',
  riskLevel: 'MEDIUM',
  description: '',
  inspectionFrequency: 1
})

const loadData = async () => {
  areas.value = await getAreas()
}

const getRiskTagType = (level) => {
  const types = { 'LOW': 'success', 'MEDIUM': 'info', 'HIGH': 'warning', 'SEVERE': 'danger' }
  return types[level] || 'info'
}

const getStatusTagType = (status) => {
  const types = { 'NORMAL': 'success', 'LOCKED': 'warning', 'SUSPENDED': 'danger' }
  return types[status] || 'info'
}

const showAddDialog = () => {
  isEdit.value = false
  Object.assign(form, { id: '', name: '', location: '', riskLevel: 'MEDIUM', description: '', inspectionFrequency: 1 })
  dialogVisible.value = true
}

const editArea = (row) => {
  isEdit.value = true
  Object.assign(form, { ...row, riskLevel: row.riskLevel })
  dialogVisible.value = true
}

const saveArea = async () => {
  if (isEdit.value) {
    await updateArea(form.id, form)
    ElMessage.success('更新成功')
  } else {
    await createArea(form)
    ElMessage.success('创建成功')
  }
  dialogVisible.value = false
  loadData()
}

const lockArea = async (row) => {
  await ElMessageBox.prompt('请输入锁定原因', '锁定区域')
    .then(async ({ value }) => {
      await lockAreaApi(row.id, value)
      ElMessage.success('锁定成功')
      loadData()
    })
}

const suspendArea = async (row) => {
  await ElMessageBox.prompt('请输入停工原因', '停工区域')
    .then(async ({ value }) => {
      await suspendAreaApi(row.id, value)
      ElMessage.success('已停工')
      loadData()
    })
}

const unlockArea = async (row) => {
  await unlockAreaApi(row.id)
  ElMessage.success('已解锁')
  loadData()
}

const deleteArea = async (row) => {
  await ElMessageBox.confirm('确定删除此区域？', '提示')
    .then(async () => {
      await delArea(row.id)
      ElMessage.success('删除成功')
      loadData()
    })
}

onMounted(() => {
  loadData()
})
</script>
