<template>
  <div class="product-detail">
    <div class="container">
      <el-backtop :right="40" :bottom="40" />
      <div v-if="product" class="detail-content">
        <div class="product-images">
          <img v-for="(image, index) in product.images" :key="index" :src="image" alt="商品图片">
        </div>
        <div class="product-info">
          <h2>{{ product.title }}</h2>
          <p class="price">¥{{ product.price }}</p>
          <div class="info-item">
            <span class="label">分类：</span>
            <span>{{ product.categoryName }}</span>
          </div>
          <div class="info-item">
            <span class="label">发布者：</span>
            <span>{{ product.username }}</span>
          </div>
          <div class="info-item">
            <span class="label">浏览次数：</span>
            <span>{{ product.viewCount }}</span>
          </div>
          <el-button type="primary" size="large" style="margin-top: 2rem;">联系卖家</el-button>
        </div>
        <div class="product-description">
          <h3>商品描述</h3>
          <p>{{ product.description }}</p>
        </div>
      </div>
      <div v-else class="loading">
        <el-skeleton :rows="10" animated />
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import { getProductDetail } from '../../api/product'

const route = useRoute()
const product = ref(null)

onMounted(async () => {
  const id = route.params.id
  if (id) {
    try {
      const response = await getProductDetail(id)
      product.value = response
    } catch (error) {
      console.error('获取商品详情失败:', error)
    }
  }
})
</script>

<style scoped>
.container {
  max-width: 1200px;
  margin: 3rem auto;
}

.detail-content {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 2rem;
  background-color: #fff;
  padding: 2rem;
  border-radius: 8px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

.product-images {
  display: flex;
  flex-direction: column;
  gap: 1rem;
}

.product-images img {
  width: 100%;
  max-height: 400px;
  object-fit: cover;
  border-radius: 8px;
}

.product-info h2 {
  margin-bottom: 1rem;
  color: #333;
}

.price {
  font-size: 1.8rem;
  font-weight: bold;
  color: #F56C6C;
  margin-bottom: 2rem;
}

.info-item {
  margin-bottom: 1rem;
  display: flex;
  align-items: center;
}

.label {
  font-weight: bold;
  margin-right: 1rem;
  color: #666;
}

.product-description {
  grid-column: 1 / -1;
  margin-top: 2rem;
  padding-top: 2rem;
  border-top: 1px solid #e0e0e0;
}

.product-description h3 {
  margin-bottom: 1rem;
  color: #333;
}

.product-description p {
  line-height: 1.6;
  color: #666;
}

.loading {
  background-color: #fff;
  padding: 2rem;
  border-radius: 8px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}
</style>