import Vue from 'vue'
import VueRouter from 'vue-router'

Vue.use(VueRouter)

import Home from '@/views/Home.vue'
import Login from '@/views/Login.vue'
import Register from '@/views/Register.vue'
import ArticleDetail from '@/views/ArticleDetail.vue'
import ActivityDetail from '@/views/ActivityDetail.vue'
import WriteArticle from '@/views/WriteArticle.vue'
import Profile from '@/views/Profile.vue'
import Search from '@/views/Search.vue'

const routes = [
  { path: '/', name: 'Home', component: Home },
  { path: '/login', name: 'Login', component: Login },
  { path: '/register', name: 'Register', component: Register },
  { path: '/article/:id', name: 'ArticleDetail', component: ArticleDetail },
  { path: '/activity/:id', name: 'ActivityDetail', component: ActivityDetail },
  { path: '/write', name: 'WriteArticle', component: WriteArticle },
  {
    path: '/profile',
    name: 'Profile',
    component: Profile,
    meta: { requiresAuth: true }
  },
  { path: '/search', name: 'Search', component: Search }
]

const router = new VueRouter({
  mode: 'history',
  routes
})

router.beforeEach((to, from, next) => {
  if (to.matched.some(record => record.meta.requiresAuth)) {
    if (!router.app.$store || !router.app.$store.state.isLoggedIn) {
      next({ path: '/login', query: { redirect: to.fullPath } })
    } else {
      next()
    }
  } else {
    next()
  }
})

export default router
