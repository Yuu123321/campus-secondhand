<template>
  <div class="login">
    <div class="container">
      <div class="login-form">
        <h2>用户登录</h2>
        <el-form :model="loginForm" :rules="rules" ref="loginFormRef">
          <el-form-item label="用户名" prop="username">
            <el-input v-model="loginForm.username" placeholder="请输入用户名"></el-input>
          </el-form-item>
          <el-form-item label="密码" prop="password">
            <el-input type="password" v-model="loginForm.password" placeholder="请输入密码"></el-input>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" @click="handleLogin" style="width: 100%">登录</el-button>
          </el-form-item>
          <el-form-item>
            <span>还没有账号？</span>
            <router-link to="/register">立即注册</router-link>
          </el-form-item>
        </el-form>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { login } from '../../api/user'
import { ElMessage } from 'element-plus'

const router = useRouter()
const loginFormRef = ref(null)
const loginForm = ref({
  username: '',
  password: ''
})

const rules = {
  username: [
    { required: true, message: '请输入用户名', trigger: 'blur' }
  ],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' }
  ]
}

const handleLogin = async () => {
  if (!loginFormRef.value) return
  
  try {
    await loginFormRef.value.validate()
    const response = await login(loginForm.value)
    
    // 保存 token 和用户信息到本地存储
    localStorage.setItem('token', response.token)
    localStorage.setItem('user', JSON.stringify(response.user))
    
    ElMessage.success('登录成功')
    router.push('/')
  } catch (error) {
    if (error.response) {
      ElMessage.error(error.response.data)
    } else {
      ElMessage.error('登录失败，请稍后重试')
    }
  }
}
</script>

<style scoped>
.container {
  max-width: 400px;
  margin: 5rem auto;
}

.login-form {
  background-color: #fff;
  padding: 2rem;
  border-radius: 8px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

.login-form h2 {
  text-align: center;
  margin-bottom: 2rem;
  color: #333;
}

.el-form-item:last-child {
  text-align: center;
  margin-top: 1.5rem;
}

.el-form-item a {
  color: #409EFF;
  text-decoration: none;
}
</style>