<template>
  <div class="product-list">
    <div class="container">
      <h2>商品列表</h2>
      <div class="filter">
        <el-select v-model="categoryId" placeholder="选择分类">
          <el-option label="全部分类" value="0"></el-option>
          <el-option v-for="category in categories" :key="category.id" :label="category.name" :value="category.id"></el-option>
        </el-select>
        <el-input v-model="keyword" placeholder="搜索商品" style="width: 300px; margin-left: 1rem">
          <template #append>
            <el-button @click="handleSearch">搜索</el-button>
          </template>
        </el-input>
      </div>
      <div class="products">
        <div v-for="product in products" :key="product.id" class="product-card">
          <router-link :to="`/product/detail/${product.id}`">
            <img :src="product.images[0] || 'https://via.placeholder.com/200'" alt="商品图片">
            <h3>{{ product.title }}</h3>
            <p class="price">¥{{ product.price }}</p>
            <p class="seller">{{ product.username }}</p>
          </router-link>
        </div>
      </div>
      <div class="pagination">
        <el-pagination
          v-model:current-page="currentPage"
          v-model:page-size="pageSize"
          :page-sizes="[10, 20, 50]"
          layout="total, sizes, prev, pager, next, jumper"
          :total="total"
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
        />
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getProductList } from '../../api/product'
import { getCategoryList } from '../../api/category'

const products = ref([])
const categories = ref([])
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(0)
const categoryId = ref(0)
const keyword = ref('')

onMounted(async () => {
  // 获取分类列表
  try {
    const categoryResponse = await getCategoryList()
    categories.value = categoryResponse
  } catch (error) {
    console.error('获取分类列表失败:', error)
  }
  
  // 获取商品列表
  await loadProducts()
})

const loadProducts = async () => {
  try {
    const response = await getProductList(currentPage.value, pageSize.value)
    products.value = response
    // 模拟总数据量
    total.value = 100
  } catch (error) {
    console.error('获取商品列表失败:', error)
  }
}

const handleSizeChange = (size) => {
  pageSize.value = size
  loadProducts()
}

const handleCurrentChange = (current) => {
  currentPage.value = current
  loadProducts()
}

const handleSearch = () => {
  // 搜索功能实现
  console.log('搜索关键词:', keyword.value)
  // 实际项目中需要调用搜索接口
}
</script>

<style scoped>
.container {
  max-width: 1200px;
  margin: 3rem auto;
}

.filter {
  margin-bottom: 2rem;
  display: flex;
  align-items: center;
}

.products {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
  gap: 2rem;
  margin-bottom: 2rem;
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

.pagination {
  display: flex;
  justify-content: center;
  margin-top: 2rem;
}
</style>