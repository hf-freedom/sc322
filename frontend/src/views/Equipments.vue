<template>
  <div class="page-container">
    <div class="page-header">
      <h2>设备管理</h2>
      <el-button type="primary" @click="showAddDialog">
        <el-icon><Plus /></el-icon>
        新增设备
      </el-button>
    </div>

    <el-card>
      <el-table :data="equipments" border>
        <el-table-column prop="name" label="设备名称" />
        <el-table-column prop="type" label="设备类型" />
        <el-table-column prop="model" label="型号" />
        <el-table-column prop="areaName" label="所属区域">
          <template #default="{ row }">
            {{ getAreaName(row.areaId) }}
          </template>
        </el-table-column>
        <el-table-column prop="riskLevel.description" label="风险等级" width="120">
          <template #default="{ row }">
            <el-tag :type="getRiskTagType(row.riskLevel)">{{ row.riskLevel?.description }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="100" />
        <el-table-column prop="manufacturer" label="生产厂家" />
        <el-table-column label="操作" width="150">
          <template #default="{ row }">
            <el-button size="small" @click="editEquipment(row)">编辑</el-button>
            <el-button size="small" type="danger" @click="deleteEquipment(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑设备' : '新增设备'" width="500px">
      <el-form :model="form" label-width="100px">
        <el-form-item label="设备名称">
          <el-input v-model="form.name" />
        </el-form-item>
        <el-form-item label="设备类型">
          <el-input v-model="form.type" />
        </el-form-item>
        <el-form-item label="型号">
          <el-input v-model="form.model" />
        </el-form-item>
        <el-form-item label="所属区域">
          <el-select v-model="form.areaId" style="width: 100%">
            <el-option v-for="area in areas" :key="area.id" :label="area.name" :value="area.id" />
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
        <el-form-item label="状态">
          <el-input v-model="form.status" />
        </el-form-item>
        <el-form-item label="生产厂家">
          <el-input v-model="form.manufacturer" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="saveEquipment">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getEquipments, createEquipment, updateEquipment, deleteEquipment as delEquipment } from '../api/equipment'
import { getAreas } from '../api/area'

const equipments = ref([])
const areas = ref([])
const dialogVisible = ref(false)
const isEdit = ref(false)
const form = reactive({
  id: '',
  name: '',
  type: '',
  model: '',
  areaId: '',
  riskLevel: 'MEDIUM',
  status: '运行中',
  manufacturer: ''
})

const loadData = async () => {
  equipments.value = await getEquipments()
  areas.value = await getAreas()
}

const getAreaName = (areaId) => {
  const area = areas.value.find(a => a.id === areaId)
  return area ? area.name : ''
}

const getRiskTagType = (level) => {
  const types = { 'LOW': 'success', 'MEDIUM': 'info', 'HIGH': 'warning', 'SEVERE': 'danger' }
  return types[level] || 'info'
}

const showAddDialog = () => {
  isEdit.value = false
  Object.assign(form, { id: '', name: '', type: '', model: '', areaId: '', riskLevel: 'MEDIUM', status: '运行中', manufacturer: '' })
  dialogVisible.value = true
}

const editEquipment = (row) => {
  isEdit.value = true
  Object.assign(form, { ...row, riskLevel: row.riskLevel })
  dialogVisible.value = true
}

const saveEquipment = async () => {
  if (isEdit.value) {
    await updateEquipment(form.id, form)
    ElMessage.success('更新成功')
  } else {
    await createEquipment(form)
    ElMessage.success('创建成功')
  }
  dialogVisible.value = false
  loadData()
}

const deleteEquipment = async (row) => {
  await ElMessageBox.confirm('确定删除此设备？', '提示')
    .then(async () => {
      await delEquipment(row.id)
      ElMessage.success('删除成功')
      loadData()
    })
}

onMounted(() => {
  loadData()
})
</script>
