<template>
  <div class="page-container">
    <div class="page-header">
      <h2>隐患管理</h2>
      <el-button type="primary" @click="showAddDialog">
        <el-icon><Plus /></el-icon>
        提交隐患
      </el-button>
    </div>

    <el-card>
      <el-table :data="dangers" border>
        <el-table-column prop="areaName" label="区域" width="120" />
        <el-table-column label="区域状态" width="120">
          <template #default="{ row }">
            <el-tag :type="getAreaStatusTagType(getAreaStatus(row.areaId))">
              {{ getAreaStatusDesc(row.areaId) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="equipmentName" label="设备" width="120" />
        <el-table-column prop="discovererName" label="发现人" width="100" />
        <el-table-column prop="discoverTime" label="发现时间" width="180" />
        <el-table-column prop="riskLevel.description" label="风险等级" width="120">
          <template #default="{ row }">
            <el-tag :type="getRiskTagType(row.riskLevel)">{{ row.riskLevel?.description }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="description" label="隐患描述" show-overflow-tooltip />
        <el-table-column prop="location" label="具体位置" />
        <el-table-column prop="status.description" label="隐患状态" width="120">
          <template #default="{ row }">
            <el-tag :type="getStatusTagType(row.status)">{{ row.status?.description }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="150">
          <template #default="{ row }">
            <el-button size="small" @click="viewDetail(row)">详情</el-button>
            <el-button size="small" type="danger" @click="deleteDanger(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog v-model="dialogVisible" title="提交隐患" width="600px">
      <el-form :model="form" label-width="100px">
        <el-form-item label="选择区域">
          <el-select v-model="form.areaId" style="width: 100%" @change="onAreaChange">
            <el-option v-for="area in areas" :key="area.id" :label="area.name" :value="area.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="选择设备">
          <el-select v-model="form.equipmentId" style="width: 100%">
            <el-option v-for="eq in areaEquipments" :key="eq.id" :label="eq.name" :value="eq.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="风险等级">
          <el-select v-model="form.riskLevel" style="width: 100%">
            <el-option label="低风险" value="LOW" />
            <el-option label="中风险" value="MEDIUM" />
            <el-option label="高风险" value="HIGH" />
            <el-option label="严重风险" value="SEVERE" />
          </el-select>
        </el-form-item>
        <el-form-item label="隐患描述">
          <el-input v-model="form.description" type="textarea" :rows="3" />
        </el-form-item>
        <el-form-item label="具体位置">
          <el-input v-model="form.location" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitDanger">提交</el-button>
      </template>
    </el-dialog>

    <el-dialog v-model="detailDialogVisible" title="隐患详情" width="600px">
      <el-descriptions :column="2" border>
        <el-descriptions-item label="区域">{{ currentDanger?.areaName }}</el-descriptions-item>
        <el-descriptions-item label="区域状态">
          <el-tag :type="getAreaStatusTagType(getAreaStatus(currentDanger?.areaId))">
            {{ getAreaStatusDesc(currentDanger?.areaId) }}
          </el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="设备">{{ currentDanger?.equipmentName }}</el-descriptions-item>
        <el-descriptions-item label="发现人">{{ currentDanger?.discovererName }}</el-descriptions-item>
        <el-descriptions-item label="发现时间">{{ currentDanger?.discoverTime }}</el-descriptions-item>
        <el-descriptions-item label="风险等级">
          <el-tag :type="getRiskTagType(currentDanger?.riskLevel)">{{ currentDanger?.riskLevel?.description }}</el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="隐患状态">
          <el-tag :type="getStatusTagType(currentDanger?.status)">{{ currentDanger?.status?.description }}</el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="描述" :span="2">{{ currentDanger?.description }}</el-descriptions-item>
        <el-descriptions-item label="位置" :span="2">{{ currentDanger?.location }}</el-descriptions-item>
        <el-descriptions-item label="整改任务ID" :span="2">{{ currentDanger?.rectificationTaskId || '无' }}</el-descriptions-item>
      </el-descriptions>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getDangers, submitDanger as submitDangerApi, deleteDanger as delDanger } from '../api/danger'
import { getAreas } from '../api/area'
import { getEquipmentsByArea } from '../api/equipment'

const dangers = ref([])
const areas = ref([])
const areaEquipments = ref([])
const dialogVisible = ref(false)
const detailDialogVisible = ref(false)
const currentDanger = ref(null)
const currentUser = ref(JSON.parse(localStorage.getItem('currentUser') || '{}'))

const form = reactive({
  areaId: '',
  equipmentId: '',
  riskLevel: 'MEDIUM',
  description: '',
  location: '',
  discovererId: '',
  discovererName: ''
})

const loadData = async () => {
  dangers.value = await getDangers()
  areas.value = await getAreas()
}

const onAreaChange = async (areaId) => {
  if (areaId) {
    areaEquipments.value = await getEquipmentsByArea(areaId)
  } else {
    areaEquipments.value = []
  }
}

const getRiskTagType = (level) => {
  const types = { 'LOW': 'success', 'MEDIUM': 'info', 'HIGH': 'warning', 'SEVERE': 'danger' }
  return types[level] || 'info'
}

const getStatusTagType = (status) => {
  const types = { 
    'SUBMITTED': 'warning', 'RECTIFYING': 'primary', 'RECHECKING': 'info', 
    'CLOSED': 'success', 'REJECTED': 'danger' 
  }
  return types[status] || 'info'
}

const getAreaStatus = (areaId) => {
  const area = areas.value.find(a => a.id === areaId)
  return area ? area.status : null
}

const getAreaStatusDesc = (areaId) => {
  const area = areas.value.find(a => a.id === areaId)
  if (!area) return '未知'
  const statusMap = { 'NORMAL': '正常生产', 'LOCKED': '已锁定', 'SUSPENDED': '已停工' }
  return statusMap[area.status] || area.status
}

const getAreaStatusTagType = (status) => {
  const types = { 'NORMAL': 'success', 'LOCKED': 'warning', 'SUSPENDED': 'danger' }
  return types[status] || 'info'
}

const showAddDialog = () => {
  Object.assign(form, { areaId: '', equipmentId: '', riskLevel: 'MEDIUM', description: '', location: '' })
  areaEquipments.value = []
  dialogVisible.value = true
}

const submitDanger = async () => {
  if (!form.areaId || !form.description) {
    ElMessage.warning('请填写必填项')
    return
  }
  form.discovererId = currentUser.value.id
  form.discovererName = currentUser.value.name
  await submitDangerApi(form)
  ElMessage.success('隐患提交成功，已自动生成整改任务并锁定相关区域')
  dialogVisible.value = false
  loadData()
}

const viewDetail = (row) => {
  currentDanger.value = row
  detailDialogVisible.value = true
}

const deleteDanger = async (row) => {
  await ElMessageBox.confirm('确定删除此隐患记录？', '提示')
    .then(async () => {
      await delDanger(row.id)
      ElMessage.success('删除成功')
      loadData()
    })
}

onMounted(() => {
  loadData()
})
</script>
