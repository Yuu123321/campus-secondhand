<template>
  <div class="profile">
    <div class="container">
      <h2>个人中心</h2>
      <div class="profile-info">
        <el-form :model="userInfo" :rules="rules" ref="profileFormRef">
          <el-form-item label="用户名">
            <el-input v-model="userInfo.username" disabled></el-input>
          </el-form-item>
          <el-form-item label="昵称" prop="nickname">
            <el-input v-model="userInfo.nickname"></el-input>
          </el-form-item>
          <el-form-item label="邮箱" prop="email">
            <el-input v-model="userInfo.email"></el-input>
          </el-form-item>
          <el-form-item label="手机号" prop="phone">
            <el-input v-model="userInfo.phone"></el-input>
          </el-form-item>
          <el-form-item label="信用评分">
            <el-input v-model="userInfo.creditScore" disabled></el-input>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" @click="handleUpdate">保存修改</el-button>
          </el-form-item>
        </el-form>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { getUserInfo, updateUser } from '../../api/user'
import { ElMessage } from 'element-plus'

const router = useRouter()
const profileFormRef = ref(null)
const userInfo = ref({
  id: '',
  username: '',
  nickname: '',
  email: '',
  phone: '',
  creditScore: 0
})

const rules = {
  nickname: [
    { required: true, message: '请输入昵称', trigger: 'blur' }
  ],
  email: [
    { required: true, message: '请输入邮箱', trigger: 'blur' },
    { type: 'email', message: '请输入正确的邮箱格式', trigger: 'blur' }
  ],
  phone: [
    { required: true, message: '请输入手机号', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号格式', trigger: 'blur' }
  ]
}

onMounted(async () => {
  // 检查登录状态
  const user = localStorage.getItem('user')
  if (!user) {
    ElMessage.error('请先登录')
    router.push('/login')
    return
  }
  
  const userObj = JSON.parse(user)
  userInfo.value.id = userObj.id
  
  // 获取用户信息
  try {
    const response = await getUserInfo(userObj.id)
    userInfo.value = { ...userInfo.value, ...response }
  } catch (error) {
    console.error('获取用户信息失败:', error)
    ElMessage.error('获取用户信息失败')
  }
})

const handleUpdate = async () => {
  if (!profileFormRef.value) return
  
  try {
    await profileFormRef.value.validate()
    
    // 提交更新
    await updateUser(userInfo.value)
    
    // 更新本地存储的用户信息
    localStorage.setItem('user', JSON.stringify(userInfo.value))
    
    ElMessage.success('修改成功')
  } catch (error) {
    if (error.response) {
      ElMessage.error(error.response.data)
    } else {
      ElMessage.error('修改失败，请稍后重试')
    }
  }
}
</script>

<style scoped>
.container {
  max-width: 600px;
  margin: 3rem auto;
}

.profile-info {
  background-color: #fff;
  padding: 2rem;
  border-radius: 8px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

h2 {
  margin-bottom: 2rem;
  color: #333;
}
</style>