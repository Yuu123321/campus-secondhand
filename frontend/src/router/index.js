import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  {
    path: '/',
    name: 'Home',
    component: () => import('../views/home/HomePage.vue')
  },
  {
    path: '/login',
    name: 'Login',
    component: () => import('../views/user/Login.vue')
  },
  {
    path: '/register',
    name: 'Register',
    component: () => import('../views/user/Register.vue')
  },
  {
    path: '/profile',
    name: 'Profile',
    component: () => import('../views/user/Profile.vue')
  },
  {
    path: '/product/list',
    name: 'ProductList',
    component: () => import('../views/product/List.vue')
  },
  {
    path: '/product/detail/:id',
    name: 'ProductDetail',
    component: () => import('../views/product/Detail.vue')
  },
  {
    path: '/product/publish',
    name: 'ProductPublish',
    component: () => import('../views/product/Publish.vue')
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router