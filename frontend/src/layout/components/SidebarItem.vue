<template>
  <div>
    <!-- 如果没有子路由，直接显示菜单项 -->
    <el-menu-item
      v-if="!hasChildren"
      :index="resolvePath"
      :class="{ 'submenu-title-noDropdown': !isNest }"
    >
      <el-icon v-if="item.meta?.icon">
        <component :is="item.meta.icon" />
      </el-icon>
      <template #title>
        <span>{{ item.meta?.title }}</span>
      </template>
    </el-menu-item>
    
    <!-- 如果有子路由，显示子菜单 -->
    <el-submenu
      v-else
      :index="resolvePath"
      popper-append-to-body
    >
      <template #title>
        <el-icon v-if="item.meta?.icon">
          <component :is="item.meta.icon" />
        </el-icon>
        <span>{{ item.meta?.title }}</span>
      </template>
      
      <SidebarItem
        v-for="child in item.children"
        :key="child.path"
        :item="child"
        :base-path="resolvePath"
        :is-nest="true"
      />
    </el-submenu>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { isExternal } from '@/utils/validate'

const props = defineProps({
  item: {
    type: Object,
    required: true
  },
  basePath: {
    type: String,
    default: ''
  },
  isNest: {
    type: Boolean,
    default: false
  }
})

// 是否有子路由
const hasChildren = computed(() => {
  return props.item.children && props.item.children.length > 0
})

// 解析路径
const resolvePath = computed(() => {
  if (isExternal(props.item.path)) {
    return props.item.path
  }
  
  // 如果是绝对路径，直接返回
  if (props.item.path.startsWith('/')) {
    return props.item.path
  }
  
  // 否则拼接路径
  if (props.basePath) {
    return `${props.basePath}/${props.item.path}`.replace(/\/+/g, '/')
  }
  
  return props.item.path
})
</script>

<style lang="scss" scoped>
.el-menu-item {
  &.is-active {
    background-color: #409EFF !important;
  }
}

.submenu-title-noDropdown {
  &.el-menu-item {
    &.is-active {
      background-color: #409EFF !important;
    }
  }
}
</style>