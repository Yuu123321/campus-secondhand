<template>
  <div class="home">
    <header class="header">
      <div class="container">
        <div class="logo">校园二手</div>
        <nav class="nav">
          <router-link to="/">首页</router-link>
          <router-link to="/product/list">商品列表</router-link>
          <router-link to="/product/publish">发布商品</router-link>
          <div class="user">
            <span v-if="!isLoggedIn" @click="handleLogin">登录</span>
            <span v-if="!isLoggedIn" @click="handleRegister">注册</span>
            <span v-else @click="handleProfile">{{ user?.nickname }}</span>
          </div>
        </nav>
      </div>
    </header>

    <main class="main">
      <div class="container">
        <h2>最新商品</h2>
        <div class="product-list">
          <div v-for="product in products" :key="product.id" class="product-card">
            <router-link :to="`/product/detail/${product.id}`">
              <img :src="product.images[0] || 'https://via.placeholder.com/200'" alt="商品图片">
              <h3>{{ product.title }}</h3>
              <p class="price">¥{{ product.price }}</p>
              <p class="seller">{{ product.username }}</p>
            </router-link>
          </div>
        </div>
      </div>
    </main>

    <footer class="footer">
      <div class="container">
        <p>© 2026 校园二手物品发布平台</p>
      </div>
    </footer>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { getProductList } from '../../api/product'

const router = useRouter()
const products = ref([])
const isLoggedIn = ref(false)
const user = ref(null)

onMounted(async () => {
  // 获取商品列表
  try {
    const response = await getProductList(1, 10)
    products.value = response
  } catch (error) {
    console.error('获取商品列表失败:', error)
  }
  
  // 检查登录状态
  const token = localStorage.getItem('token')
  const userInfo = localStorage.getItem('user')
  if (token && userInfo) {
    isLoggedIn.value = true
    user.value = JSON.parse(userInfo)
  }
})

const handleLogin = () => {
  router.push('/login')
}

const handleRegister = () => {
  router.push('/register')
}

const handleProfile = () => {
  router.push('/profile')
}
</script>

<style scoped>
.container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
}

.header {
  background-color: #fff;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  padding: 1rem 0;
  position: sticky;
  top: 0;
  z-index: 100;
}

.logo {
  font-size: 1.5rem;
  font-weight: bold;
  color: #409EFF;
  float: left;
}

.nav {
  float: right;
  display: flex;
  align-items: center;
}

.nav a {
  margin: 0 1rem;
  text-decoration: none;
  color: #333;
}

.nav a:hover {
  color: #409EFF;
}

.user {
  margin-left: 2rem;
}

.user span {
  margin: 0 0.5rem;
  cursor: pointer;
  color: #409EFF;
}

.main {
  padding: 2rem 0;
}

.product-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
  gap: 2rem;
  margin-top: 2rem;
}

.product-card {
  background-color: #fff;
  border-radius: 8px;
  overflow: hidden;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  transition: transform 0.3s ease;
}

.product-card:hover {
  transform: translateY(-5px);
}

.product-card img {
  width: 100%;
  height: 200px;
  object-fit: cover;
}

.product-card h3 {
  padding: 1rem;
  font-size: 1rem;
  color: #333;
}

.product-card .price {
  padding: 0 1rem;
  font-size: 1.2rem;
  font-weight: bold;
  color: #F56C6C;
}

.product-card .seller {
  padding: 0 1rem 1rem;
  font-size: 0.8rem;
  color: #999;
}

.footer {
  background-color: #333;
  color: #fff;
  text-align: center;
  padding: 2rem 0;
  margin-top: 2rem;
}
</style>