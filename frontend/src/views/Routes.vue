<template>
  <div class="page-container">
    <div class="page-header">
      <h2>巡检路线</h2>
      <el-button type="primary" @click="showGenerateDialog">
        <el-icon><MagicStick /></el-icon>
        生成路线
      </el-button>
    </div>

    <el-card>
      <el-table :data="routes" border>
        <el-table-column prop="name" label="路线名称" />
        <el-table-column prop="areaName" label="所属区域">
          <template #default="{ row }">
            {{ getAreaName(row.areaId) }}
          </template>
        </el-table-column>
        <el-table-column prop="riskLevel.description" label="风险等级" width="120">
          <template #default="{ row }">
            <el-tag :type="getRiskTagType(row.riskLevel)">{{ getRiskLevelDescription(row.riskLevel) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="estimatedTimeMinutes" label="预计时长(分钟)" width="140" />
        <el-table-column prop="description" label="描述" show-overflow-tooltip />
        <el-table-column prop="createTime" label="创建时间" width="180" />
        <el-table-column label="操作" width="200">
          <template #default="{ row }">
            <el-button size="small" type="primary" @click="assignTask(row)">分配任务</el-button>
            <el-button size="small" type="danger" @click="deleteRoute(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog v-model="generateDialogVisible" title="生成巡检路线" width="500px">
      <el-form :model="generateForm" label-width="100px">
        <el-form-item label="选择区域">
          <el-select v-model="generateForm.areaId" style="width: 100%">
            <el-option v-for="area in areas" :key="area.id" :label="area.name" :value="area.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="风险等级">
          <el-select v-model="generateForm.riskLevel" style="width: 100%" clearable>
            <el-option label="低风险" value="LOW" />
            <el-option label="中风险" value="MEDIUM" />
            <el-option label="高风险" value="HIGH" />
            <el-option label="严重风险" value="SEVERE" />
          </el-select>
        </el-form-item>
        <el-form-item label="设备类型">
          <el-input v-model="generateForm.equipmentType" placeholder="可选，按设备类型过滤" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="generateDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleGenerateRoutes">生成</el-button>
      </template>
    </el-dialog>

    <el-dialog v-model="assignDialogVisible" title="分配巡检任务" width="500px">
      <el-form :model="assignForm" label-width="100px">
        <el-form-item label="巡检路线">
          <el-input :value="selectedRoute?.name" disabled />
        </el-form-item>
        <el-form-item label="风险等级">
          <el-tag :type="getRiskTagType(selectedRoute?.riskLevel)">{{ getRiskLevelDescription(selectedRoute?.riskLevel) }}</el-tag>
        </el-form-item>
        <el-form-item label="选择巡检员">
          <el-select v-model="assignForm.inspectorId" style="width: 100%" placeholder="请选择巡检员">
            <el-option 
              v-for="inspector in allInspectors" 
              :key="inspector.id" 
              :label="inspector.name + (hasHighRiskQualification(inspector) ? ' (高风险资质)' : ' (无高风险资质)')" 
              :value="inspector.id"
              :disabled="isHighRisk && !hasHighRiskQualification(inspector)"
            >
              <span>{{ inspector.name }}</span>
              <el-tag 
                v-if="hasHighRiskQualification(inspector)" 
                type="success" 
                size="small"
                style="margin-left: 10px;"
              >
                高风险资质
              </el-tag>
              <el-tag 
                v-else 
                type="info" 
                size="small"
                style="margin-left: 10px;"
              >
                普通
              </el-tag>
            </el-option>
          </el-select>
          <div v-if="isHighRisk" style="margin-top: 8px;">
            <el-alert 
              title="高风险任务提示" 
              type="warning" 
              :closable="false"
              size="small"
              show-icon
            >
              <template #title>
                <span>此任务为高风险任务，仅具备"高风险作业资质"的巡检员可接收</span>
              </template>
            </el-alert>
          </div>
          <div v-if="isHighRisk && availableInspectors.length === 0" style="margin-top: 8px;">
            <el-alert 
              title="无可用巡检员" 
              type="error" 
              :closable="false"
              size="small"
              show-icon
            >
              <template #title>
                <span>当前没有具备高风险作业资质的巡检员，请先为用户添加资质</span>
              </template>
            </el-alert>
          </div>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="assignDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="confirmAssign">确定分配</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getRoutes, generateRoutes, deleteRoute as delRoute } from '../api/route'
import { getAreas } from '../api/area'
import { getInspectors } from '../api/user'
import { assignTask as assignTaskApi } from '../api/task'

const routes = ref([])
const areas = ref([])
const inspectors = ref([])
const generateDialogVisible = ref(false)
const assignDialogVisible = ref(false)
const selectedRoute = ref(null)

const generateForm = reactive({
  areaId: '',
  riskLevel: '',
  equipmentType: ''
})

const assignForm = reactive({
  routeId: '',
  inspectorId: ''
})

const isHighRisk = computed(() => {
  const level = selectedRoute.value?.riskLevel
  return level === 'HIGH' || level === 'SEVERE'
})

const hasHighRiskQualification = (inspector) => {
  return inspector.qualifications && inspector.qualifications.includes('HIGH_RISK_CERTIFIED')
}

const availableInspectors = computed(() => {
  if (isHighRisk.value) {
    return inspectors.value.filter(i => hasHighRiskQualification(i))
  }
  return inspectors.value
})

const allInspectors = computed(() => inspectors.value)

const loadData = async () => {
  routes.value = await getRoutes()
  areas.value = await getAreas()
  inspectors.value = await getInspectors(false)
}

const getAreaName = (areaId) => {
  const area = areas.value.find(a => a.id === areaId)
  return area ? area.name : ''
}

const getRiskTagType = (level) => {
  const types = { 'LOW': 'success', 'MEDIUM': 'info', 'HIGH': 'warning', 'SEVERE': 'danger' }
  return types[level] || 'info'
}

const getRiskLevelDescription = (level) => {
  const descriptions = { 'LOW': '低风险', 'MEDIUM': '中风险', 'HIGH': '高风险', 'SEVERE': '严重风险' }
  return descriptions[level] || level
}

const showGenerateDialog = () => {
  generateForm.areaId = ''
  generateForm.riskLevel = ''
  generateForm.equipmentType = ''
  generateDialogVisible.value = true
}

const handleGenerateRoutes = async () => {
  if (!generateForm.areaId) {
    ElMessage.warning('请选择区域')
    return
  }
  await generateRoutes(generateForm)
  ElMessage.success('路线生成成功')
  generateDialogVisible.value = false
  loadData()
}

const assignTask = (route) => {
  selectedRoute.value = route
  assignForm.routeId = route.id
  assignForm.inspectorId = ''
  assignDialogVisible.value = true
}

const confirmAssign = async () => {
  if (!assignForm.inspectorId) {
    ElMessage.warning('请选择巡检员')
    return
  }
  
  const selectedInspector = inspectors.value.find(i => i.id === assignForm.inspectorId)
  if (isHighRisk.value && selectedInspector && !hasHighRiskQualification(selectedInspector)) {
    ElMessage.error('该巡检员不具备高风险作业资质，无法分配此任务')
    return
  }
  
  try {
    await assignTaskApi(assignForm)
    ElMessage.success('任务分配成功')
    assignDialogVisible.value = false
  } catch (e) {
    ElMessage.error(e.message || '分配失败')
  }
}

const deleteRoute = async (row) => {
  await ElMessageBox.confirm('确定删除此路线？', '提示')
    .then(async () => {
      await delRoute(row.id)
      ElMessage.success('删除成功')
      loadData()
    })
}

onMounted(() => {
  loadData()
})
</script>
