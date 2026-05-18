<template>
  <div class="dashboard">
    <h2 class="page-title">数据概览</h2>
    
    <el-row :gutter="20" class="stats-cards">
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-icon high-risk">
              <el-icon><Warning /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ stats.highRiskAreaCount || 0 }}</div>
              <div class="stat-label">高风险区域</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-icon danger">
              <el-icon><CircleClose /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ stats.unrectifiedDangerCount || 0 }}</div>
              <div class="stat-label">未整改隐患</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-icon success">
              <el-icon><CircleCheck /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ stats.inspectionCompletionRate || 0 }}%</div>
              <div class="stat-label">巡检完成率</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-icon warning">
              <el-icon><Lock /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ stats.lockedAreaCount || 0 }}</div>
              <div class="stat-label">已锁定区域</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" class="stats-cards">
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-icon pending">
              <el-icon><Clock /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ stats.pendingTaskCount || 0 }}</div>
              <div class="stat-label">待处理任务</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-icon in-progress">
              <el-icon><Loading /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ stats.inProgressTaskCount || 0 }}</div>
              <div class="stat-label">进行中任务</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-icon timeout">
              <el-icon><Timer /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ stats.timeoutTaskCount || 0 }}</div>
              <div class="stat-label">已超时任务</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-icon severe">
              <el-icon><Aim /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ stats.severeDangerCount || 0 }}</div>
              <div class="stat-label">严重隐患</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" class="detail-cards">
      <el-col :span="12">
        <el-card>
          <template #header>
            <div class="card-header">
              <span>区域状态分布</span>
              <el-button size="small" type="primary" @click="loadData">刷新</el-button>
            </div>
          </template>
          <el-table :data="areas" border>
            <el-table-column prop="name" label="区域名称" />
            <el-table-column prop="riskLevel.description" label="风险等级">
              <template #default="{ row }">
                <el-tag :type="getRiskTagType(row.riskLevel)">{{ row.riskLevel?.description }}</el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="status.description" label="状态">
              <template #default="{ row }">
                <el-tag :type="getStatusTagType(row.status)">{{ row.status?.description }}</el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="consecutiveDangerCount" label="连续隐患次数" />
            <el-table-column prop="inspectionFrequency" label="巡检频率" />
          </el-table>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card>
          <template #header>
            <div class="card-header">
              <span>未关闭隐患列表</span>
            </div>
          </template>
          <el-table :data="unclosedDangers" border>
            <el-table-column prop="areaName" label="区域" />
            <el-table-column prop="equipmentName" label="设备" />
            <el-table-column prop="riskLevel.description" label="风险等级">
              <template #default="{ row }">
                <el-tag :type="getRiskTagType(row.riskLevel)">{{ row.riskLevel?.description }}</el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="description" label="隐患描述" show-overflow-tooltip />
            <el-table-column prop="status.description" label="状态">
              <template #default="{ row }">
                <el-tag type="warning">{{ row.status?.description }}</el-tag>
              </template>
            </el-table-column>
          </el-table>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { getLatestStatistics } from '../api/statistics'
import { getAreas } from '../api/area'
import { getUnclosedDangers } from '../api/danger'

const stats = ref({})
const areas = ref([])
const unclosedDangers = ref([])

const loadData = async () => {
  try {
    stats.value = await getLatestStatistics()
    areas.value = await getAreas()
    unclosedDangers.value = await getUnclosedDangers()
  } catch (e) {
    ElMessage.error('加载数据失败')
  }
}

const getRiskTagType = (level) => {
  const types = { 'LOW': 'success', 'MEDIUM': 'info', 'HIGH': 'warning', 'SEVERE': 'danger' }
  return types[level] || 'info'
}

const getStatusTagType = (status) => {
  const types = { 'NORMAL': 'success', 'LOCKED': 'warning', 'SUSPENDED': 'danger' }
  return types[status] || 'info'
}

onMounted(() => {
  loadData()
})
</script>

<style scoped>
.dashboard {
  padding: 0;
}
.page-title {
  margin: 0 0 20px 0;
  color: #333;
}
.stats-cards {
  margin-bottom: 20px;
}
.stat-card {
  border-radius: 8px;
}
.stat-content {
  display: flex;
  align-items: center;
  gap: 15px;
}
.stat-icon {
  width: 60px;
  height: 60px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 28px;
  color: white;
}
.high-risk { background: linear-gradient(135deg, #ff6b6b, #ee5a24); }
.danger { background: linear-gradient(135deg, #f093fb, #f5576c); }
.success { background: linear-gradient(135deg, #4facfe, #00f2fe); }
.warning { background: linear-gradient(135deg, #fa709a, #fee140); }
.pending { background: linear-gradient(135deg, #a8edea, #fed6e3); }
.in-progress { background: linear-gradient(135deg, #667eea, #764ba2); }
.timeout { background: linear-gradient(135deg, #ff9a9e, #fecfef); }
.severe { background: linear-gradient(135deg, #ff0844, #ffb199); }
.stat-info {
  flex: 1;
}
.stat-value {
  font-size: 28px;
  font-weight: bold;
  color: #333;
}
.stat-label {
  font-size: 14px;
  color: #999;
}
.detail-cards {
  margin-top: 20px;
}
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
</style>
