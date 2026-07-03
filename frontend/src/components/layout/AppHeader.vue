<template>
  <div class="header-nav">
    <div class="nav-content">
      <div class="logo" @click="$router.push('/')">
        <i class="fas fa-blog"></i> Tech Blog
      </div>
      <div class="nav-menu">
        <router-link class="nav-item" to="/">
          <i class="fas fa-home"></i> 首页
        </router-link>
        <router-link v-if="isLoggedIn" class="nav-item" to="/write">
          <i class="fas fa-pen"></i> 写文章
        </router-link>
        <router-link class="nav-item" to="/search">
          <i class="fas fa-search"></i> 搜索
        </router-link>
        <router-link v-if="isLoggedIn" class="nav-item" to="/profile">
          <i class="fas fa-user"></i> 个人中心
        </router-link>
        <router-link v-if="!isLoggedIn" class="nav-item" to="/login">
          <i class="fas fa-sign-in-alt"></i> 登录
        </router-link>
        <router-link v-if="!isLoggedIn" class="nav-item" to="/register">
          <i class="fas fa-user-plus"></i> 注册
        </router-link>
        <el-button v-if="isLoggedIn" type="text" @click="handleLogout">
          <i class="fas fa-sign-out-alt"></i> 退出
        </el-button>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'AppHeader',
  computed: {
    isLoggedIn() {
      return this.$store.state.isLoggedIn
    }
  },
  methods: {
    handleLogout() {
      this.$store.dispatch('logout').then(() => {
        this.$router.push('/')
      })
    }
  }
}
</script>

<style scoped>
.header-nav {
  background: rgba(255, 255, 255, 0.95);
  backdrop-filter: blur(10px);
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.1);
  padding: 15px 0;
  position: sticky;
  top: 0;
  z-index: 1000;
}

.nav-content {
  max-width: 1400px;
  margin: 0 auto;
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 20px;
}

.logo {
  font-size: 28px;
  font-weight: bold;
  background: linear-gradient(45deg, #667eea, #764ba2);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  cursor: pointer;
}

.nav-menu {
  display: flex;
  gap: 30px;
  align-items: center;
}

.nav-item {
  color: #333;
  text-decoration: none;
  font-size: 16px;
  transition: all 0.3s;
  cursor: pointer;
}

.nav-item:hover {
  color: #667eea;
  transform: translateY(-2px);
}

.nav-item.router-link-active {
  color: #667eea;
}
</style>
