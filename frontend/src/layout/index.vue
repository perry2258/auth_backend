<template>
  <div class="app-wrapper">
    <div class="sidebar-container">
      <Sidebar />
    </div>
    <div class="main-container">
      <div class="navbar-container">
        <Navbar />
      </div>
      <div class="app-main">
        <router-view v-slot="{ Component }">
          <transition name="fade" mode="out-in">
            <component :is="Component" />
          </transition>
        </router-view>
      </div>
    </div>
  </div>
</template>

<script setup>
import Sidebar from './components/Sidebar.vue'
import Navbar from './components/Navbar.vue'
import { useAppStore } from '@/stores/app'

const appStore = useAppStore()
</script>

<style lang="scss" scoped>
.app-wrapper {
  display: flex;
  height: 100vh;
  width: 100%;
  
  .sidebar-container {
    width: 210px;
    height: 100%;
    position: fixed;
    font-size: 0;
    top: 0;
    bottom: 0;
    left: 0;
    z-index: 1001;
    overflow: hidden;
    transition: width 0.28s;
    
    .sidebar-logo {
      height: 50px;
      line-height: 50px;
      text-align: center;
      background: #2b2f3a;
      
      .logo-title {
        color: #fff;
        font-size: 16px;
        font-weight: 600;
      }
    }
  }
  
  .main-container {
    margin-left: 210px;
    width: calc(100% - 210px);
    position: relative;
    height: 100%;
    transition: margin-left 0.28s, width 0.28s;
    
    .navbar-container {
      height: 50px;
      overflow: hidden;
      position: relative;
      background: #fff;
      box-shadow: 0 1px 4px rgba(0, 21, 41, 0.08);
    }
    
    .app-main {
      width: 100%;
      position: relative;
      overflow-y: auto;
      overflow-x: hidden;
      height: calc(100vh - 50px);
      background-color: #f0f2f5;
      padding: 0;
      margin: 0;
    }
  }
}

.fade-enter-active,
.fade-leave-active {
  transition: opacity 0.28s;
}

.fade-enter-from,
.fade-leave-to {
  opacity: 0;
}
</style>