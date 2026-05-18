<template>
  <el-container class="app-container">
    <el-header class="header">
      <div class="header-content">
        <div class="logo">
          <el-icon size="32"><Warning /></el-icon>
          <span class="title">矿山安全巡检系统</span>
        </div>
        <div class="user-info">
          <el-tag v-if="currentUser" type="primary">{{ currentUser.name }} - {{ currentUser.role }}</el-tag>
          <el-button v-if="currentUser" @click="logout" size="small">退出</el-button>
        </div>
      </div>
    </el-header>
    <el-container>
      <el-aside width="220px" class="aside">
        <el-menu
          :default-active="activeMenu"
          router
          background-color="#2c3e50"
          text-color="#fff"
          active-text-color="#ffd04b"
        >
          <el-menu-item index="/dashboard">
            <el-icon><DataAnalysis /></el-icon>
            <span>数据概览</span>
          </el-menu-item>
          <el-menu-item index="/areas">
            <el-icon><Location /></el-icon>
            <span>区域管理</span>
          </el-menu-item>
          <el-menu-item index="/equipments">
            <el-icon><Setting /></el-icon>
            <span>设备管理</span>
          </el-menu-item>
          <el-menu-item index="/routes">
            <el-icon><Guide /></el-icon>
            <span>巡检路线</span>
          </el-menu-item>
          <el-menu-item index="/tasks">
            <el-icon><List /></el-icon>
            <span>巡检任务</span>
          </el-menu-item>
          <el-menu-item index="/dangers">
            <el-icon><Warning /></el-icon>
            <span>隐患管理</span>
          </el-menu-item>
          <el-menu-item index="/rectifications">
            <el-icon><Tools /></el-icon>
            <span>整改管理</span>
          </el-menu-item>
          <el-menu-item index="/users">
            <el-icon><User /></el-icon>
            <span>用户管理</span>
          </el-menu-item>
        </el-menu>
      </el-aside>
      <el-main class="main">
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'

const route = useRoute()
const router = useRouter()
const currentUser = ref(null)

const activeMenu = computed(() => route.path)

onMounted(() => {
  const user = localStorage.getItem('currentUser')
  if (user) {
    currentUser.value = JSON.parse(user)
  } else {
    router.push('/login')
  }
})

const logout = () => {
  localStorage.removeItem('currentUser')
  currentUser.value = null
  ElMessage.success('退出成功')
  router.push('/login')
}
</script>

<style scoped>
.app-container {
  height: 100vh;
}
.header {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  padding: 0;
}
.header-content {
  display: flex;
  justify-content: space-between;
  align-items: center;
  height: 100%;
  padding: 0 20px;
}
.logo {
  display: flex;
  align-items: center;
  gap: 10px;
}
.title {
  font-size: 20px;
  font-weight: bold;
}
.user-info {
  display: flex;
  align-items: center;
  gap: 15px;
}
.aside {
  background-color: #2c3e50;
}
.main {
  background-color: #f5f7fa;
  padding: 20px;
}
</style>
