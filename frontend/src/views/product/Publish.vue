<template>
  <div class="product-publish">
    <div class="container">
      <h2>发布商品</h2>
      <el-form :model="productForm" :rules="rules" ref="productFormRef">
        <el-form-item label="商品标题" prop="title">
          <el-input v-model="productForm.title" placeholder="请输入商品标题"></el-input>
        </el-form-item>
        <el-form-item label="商品分类" prop="categoryId">
          <el-select v-model="productForm.categoryId" placeholder="请选择商品分类">
            <el-option v-for="category in categories" :key="category.id" :label="category.name" :value="category.id"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="商品价格" prop="price">
          <el-input type="number" v-model="productForm.price" placeholder="请输入商品价格"></el-input>
        </el-form-item>
        <el-form-item label="商品描述" prop="description">
          <el-input type="textarea" v-model="productForm.description" placeholder="请输入商品描述" rows="5"></el-input>
        </el-form-item>
        <el-form-item label="商品图片" prop="images">
          <el-upload
            action="#"
            :multiple="true"
            :on-change="handleImageChange"
            :on-remove="handleImageRemove"
            list-type="picture"
          >
            <el-button type="primary">上传图片</el-button>
          </el-upload>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handlePublish">发布商品</el-button>
        </el-form-item>
      </el-form>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { publishProduct } from '../../api/product'
import { getCategoryList } from '../../api/category'
import { ElMessage } from 'element-plus'

const router = useRouter()
const productFormRef = ref(null)
const productForm = ref({
  title: '',
  categoryId: '',
  price: '',
  description: '',
  images: []
})

const categories = ref([])

const rules = {
  title: [
    { required: true, message: '请输入商品标题', trigger: 'blur' },
    { min: 3, max: 50, message: '标题长度在 3-50 之间', trigger: 'blur' }
  ],
  categoryId: [
    { required: true, message: '请选择商品分类', trigger: 'change' }
  ],
  price: [
    { required: true, message: '请输入商品价格', trigger: 'blur' },
    { type: 'number', min: 0.01, message: '价格必须大于 0', trigger: 'blur' }
  ],
  description: [
    { required: true, message: '请输入商品描述', trigger: 'blur' }
  ],
  images: [
    { required: true, message: '请上传商品图片', trigger: 'change' }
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
  
  // 获取分类列表
  try {
    const response = await getCategoryList()
    categories.value = response
  } catch (error) {
    console.error('获取分类列表失败:', error)
  }
})

const handleImageChange = (file, fileList) => {
  // 实际项目中需要上传图片到服务器，这里简化处理
  // 模拟图片 URL
  const imageUrl = `https://via.placeholder.com/200?text=Image+${fileList.length}`
  productForm.value.images.push(imageUrl)
}

const handleImageRemove = (file, fileList) => {
  // 移除图片
  productForm.value.images = fileList.map(item => item.url)
}

const handlePublish = async () => {
  if (!productFormRef.value) return
  
  try {
    await productFormRef.value.validate()
    
    // 获取用户信息
    const user = JSON.parse(localStorage.getItem('user'))
    
    // 构建商品数据
    const productData = {
      ...productForm.value,
      userId: user.id
    }
    
    // 发布商品
    await publishProduct(productData)
    
    ElMessage.success('商品发布成功')
    router.push('/')
  } catch (error) {
    if (error.response) {
      ElMessage.error(error.response.data)
    } else {
      ElMessage.error('发布失败，请稍后重试')
    }
  }
}
</script>

<style scoped>
.container {
  max-width: 800px;
  margin: 3rem auto;
}

.product-publish {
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