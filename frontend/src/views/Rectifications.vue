<template>
  <div class="page-container">
    <div class="page-header">
      <h2>整改管理</h2>
    </div>

    <el-card>
      <el-table :data="rectifications" border>
        <el-table-column prop="areaName" label="区域" width="120">
          <template #default="{ row }">
            {{ getAreaName(row.areaId) }}
          </template>
        </el-table-column>
        <el-table-column prop="description" label="隐患描述" show-overflow-tooltip />
        <el-table-column prop="requirement" label="整改要求" show-overflow-tooltip />
        <el-table-column prop="responsiblePersonName" label="责任人" width="100" />
        <el-table-column prop="createTime" label="创建时间" width="180" />
        <el-table-column prop="deadline" label="截止时间" width="180" />
        <el-table-column prop="status.description" label="状态" width="120">
          <template #default="{ row }">
            <el-tag :type="getStatusTagType(row.status)">{{ row.status?.description }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="submitTime" label="提交时间" width="180" />
        <el-table-column label="操作" width="280">
          <template #default="{ row }">
            <el-button size="small" type="primary" v-if="row.status === 'RECTIFYING'" @click="showSubmitDialog(row)">提交整改</el-button>
            <el-button size="small" type="warning" v-if="row.status === 'RECHECKING'" @click="showRecheckDialog(row)">复查</el-button>
            <el-button size="small" @click="viewDetail(row)">详情</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog v-model="submitDialogVisible" title="提交整改" width="500px">
      <el-form label-width="100px">
        <el-form-item label="整改措施">
          <el-input v-model="rectificationMeasure" type="textarea" :rows="4" placeholder="请输入整改措施..." />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="submitDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="confirmSubmit">提交</el-button>
      </template>
    </el-dialog>

    <el-dialog v-model="recheckDialogVisible" title="复查整改" width="500px">
      <el-form label-width="100px">
        <el-form-item label="整改措施">
          <el-input :value="selectedRect?.rectificationMeasure" type="textarea" :rows="3" disabled />
        </el-form-item>
        <el-form-item label="复查结果">
          <el-input v-model="recheckResult" type="textarea" :rows="3" placeholder="请输入复查结果..." />
        </el-form-item>
        <el-form-item label="是否通过">
          <el-radio-group v-model="recheckPassed">
            <el-radio :label="true">通过</el-radio>
            <el-radio :label="false">不通过</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="recheckDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="confirmRecheck">确认</el-button>
      </template>
    </el-dialog>

    <el-dialog v-model="detailDialogVisible" title="整改详情" width="600px">
      <el-descriptions :column="2" border>
        <el-descriptions-item label="区域">{{ getAreaName(currentRect?.areaId) }}</el-descriptions-item>
        <el-descriptions-item label="责任人">{{ currentRect?.responsiblePersonName }}</el-descriptions-item>
        <el-descriptions-item label="创建时间">{{ currentRect?.createTime }}</el-descriptions-item>
        <el-descriptions-item label="截止时间">{{ currentRect?.deadline }}</el-descriptions-item>
        <el-descriptions-item label="状态">
          <el-tag :type="getStatusTagType(currentRect?.status)">{{ currentRect?.status?.description }}</el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="提交时间">{{ currentRect?.submitTime || '-' }}</el-descriptions-item>
        <el-descriptions-item label="隐患描述" :span="2">{{ currentRect?.description }}</el-descriptions-item>
        <el-descriptions-item label="整改要求" :span="2">{{ currentRect?.requirement }}</el-descriptions-item>
        <el-descriptions-item label="整改措施" :span="2">{{ currentRect?.rectificationMeasure || '-' }}</el-descriptions-item>
        <el-descriptions-item label="复查人" v-if="currentRect?.recheckPersonName">{{ currentRect?.recheckPersonName }}</el-descriptions-item>
        <el-descriptions-item label="复查时间" v-if="currentRect?.recheckTime">{{ currentRect?.recheckTime }}</el-descriptions-item>
        <el-descriptions-item label="复查结果" :span="2" v-if="currentRect?.recheckResult">{{ currentRect?.recheckResult }}</el-descriptions-item>
      </el-descriptions>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { getRectifications, submitRectification, recheckRectification } from '../api/rectification'
import { getAreas } from '../api/area'

const rectifications = ref([])
const areas = ref([])
const submitDialogVisible = ref(false)
const recheckDialogVisible = ref(false)
const detailDialogVisible = ref(false)
const selectedRect = ref(null)
const currentRect = ref(null)
const rectificationMeasure = ref('')
const recheckResult = ref('')
const recheckPassed = ref(true)
const currentUser = ref(JSON.parse(localStorage.getItem('currentUser') || '{}'))

const loadData = async () => {
  rectifications.value = await getRectifications()
  areas.value = await getAreas()
}

const getAreaName = (areaId) => {
  const area = areas.value.find(a => a.id === areaId)
  return area ? area.name : ''
}

const getStatusTagType = (status) => {
  const types = { 
    'SUBMITTED': 'warning', 'RECTIFYING': 'primary', 'RECHECKING': 'info', 
    'CLOSED': 'success', 'REJECTED': 'danger' 
  }
  return types[status] || 'info'
}

const showSubmitDialog = (row) => {
  selectedRect.value = row
  rectificationMeasure.value = ''
  submitDialogVisible.value = true
}

const confirmSubmit = async () => {
  if (!rectificationMeasure.value.trim()) {
    ElMessage.warning('请输入整改措施')
    return
  }
  await submitRectification(selectedRect.value.id, rectificationMeasure.value)
  ElMessage.success('整改已提交，等待复查')
  submitDialogVisible.value = false
  loadData()
}

const showRecheckDialog = (row) => {
  selectedRect.value = row
  recheckResult.value = ''
  recheckPassed.value = true
  recheckDialogVisible.value = true
}

const confirmRecheck = async () => {
  if (!recheckResult.value.trim()) {
    ElMessage.warning('请输入复查结果')
    return
  }
  await recheckRectification(selectedRect.value.id, currentUser.value.id, recheckResult.value, recheckPassed.value)
  if (recheckPassed.value) {
    ElMessage.success('复查通过，隐患已关闭，相关区域已解锁')
  } else {
    ElMessage.warning('复查不通过，请重新整改')
  }
  recheckDialogVisible.value = false
  loadData()
}

const viewDetail = (row) => {
  currentRect.value = row
  detailDialogVisible.value = true
}

onMounted(() => {
  loadData()
})
</script>
