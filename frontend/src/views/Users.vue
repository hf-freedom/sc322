<template>
  <div class="page-container">
    <div class="page-header">
      <h2>用户管理</h2>
      <el-button type="primary" @click="showAddDialog">
        <el-icon><Plus /></el-icon>
        新增用户
      </el-button>
    </div>

    <el-card>
      <el-table :data="users" border>
        <el-table-column prop="name" label="姓名" width="120" />
        <el-table-column prop="username" label="用户名" width="120" />
        <el-table-column prop="role.description" label="角色" width="120">
          <template #default="{ row }">
            <el-tag :type="getRoleTagType(row.role)">{{ row.role?.description }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="phone" label="电话" width="130" />
        <el-table-column prop="qualifications" label="资质">
          <template #default="{ row }">
            <el-tag v-for="q in row.qualifications" :key="q" size="small" style="margin-right: 5px;">
              {{ getQualificationName(q) }}
            </el-tag>
            <span v-if="!row.qualifications || row.qualifications.length === 0">无</span>
          </template>
        </el-table-column>
        <el-table-column prop="available" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="row.available ? 'success' : 'info'">{{ row.available ? '可用' : '不可用' }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="180">
          <template #default="{ row }">
            <el-button size="small" @click="editUser(row)">编辑</el-button>
            <el-button size="small" type="danger" @click="deleteUser(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog v-model="dialogDialogVisible" :title="isEdit ? '编辑用户' : '新增用户'" width="500px">
      <el-form :model="form" label-width="100px">
        <el-form-item label="姓名">
          <el-input v-model="form.name" />
        </el-form-item>
        <el-form-item label="用户名">
          <el-input v-model="form.username" />
        </el-form-item>
        <el-form-item label="密码" v-if="!isEdit">
          <el-input v-model="form.password" type="password" />
        </el-form-item>
        <el-form-item label="角色">
          <el-select v-model="form.role" style="width: 100%">
            <el-option label="巡检员" value="INSPECTOR" />
            <el-option label="安全主管" value="SAFETY_MANAGER" />
            <el-option label="管理员" value="ADMIN" />
          </el-select>
        </el-form-item>
        <el-form-item label="电话">
          <el-input v-model="form.phone" />
        </el-form-item>
        <el-form-item label="资质">
          <el-checkbox-group v-model="form.qualifications">
            <el-checkbox label="HIGH_RISK_CERTIFIED">高风险作业资质</el-checkbox>
            <el-checkbox label="SAFETY_MANAGER_CERT">安全管理资质</el-checkbox>
          </el-checkbox-group>
        </el-form-item>
        <el-form-item label="状态">
          <el-switch v-model="form.available" active-text="可用" inactive-text="不可用" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="saveUser">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getUsers, createUser, updateUser, deleteUser as delUser } from '../api/user'

const users = ref([])
const dialogVisible = ref(false)
const isEdit = ref(false)
const form = reactive({
  id: '',
  name: '',
  username: '',
  password: '',
  role: 'INSPECTOR',
  phone: '',
  qualifications: [],
  available: true
})

const loadData = async () => {
  users.value = await getUsers()
}

const getRoleTagType = (role) => {
  const types = { 'INSPECTOR': '', 'SAFETY_MANAGER': 'warning', 'ADMIN': 'danger' }
  return types[role] || 'info'
}

const getQualificationName = (q) => {
  const names = { 'HIGH_RISK_CERTIFIED': '高风险作业资质', 'SAFETY_MANAGER_CERT': '安全管理资质' }
  return names[q] || q
}

const showAddDialog = () => {
  isEdit.value = false
  Object.assign(form, { id: '', name: '', username: '', password: '', role: 'INSPECTOR', phone: '', qualifications: [], available: true })
  dialogDialogVisible.value = true
}

const editUser = (row) => {
  isEdit.value = true
  Object.assign(form, { ...row, role: row.role })
  dialogDialogVisible.value = true
}

const saveUser = async () => {
  if (!form.name || !form.username) {
    ElMessage.warning('请填写必填项')
    return
  }
  if (isEdit.value) {
    await updateUser(form.id, form)
    ElMessage.success('更新成功')
  } else {
    if (!form.password) {
      ElMessage.warning('请设置密码')
      return
    }
    await createUser(form)
    ElMessage.success('创建成功')
  }
  dialogDialogVisible.value = false
  loadData()
}

const deleteUser = async (row) => {
  await ElMessageBox.confirm('确定删除此用户？', '提示')
    .then(async () => {
      await delUser(row.id)
      ElMessage.success('删除成功')
      loadData()
    })
}

onMounted(() => {
  loadData()
})
</script>
