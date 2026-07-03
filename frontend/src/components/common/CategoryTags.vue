<template>
  <div class="category-tags">
    <el-tag
      :type="currentCategory === null || currentCategory === undefined ? '' : 'info'"
      class="category-tag"
      @click="$emit('select', null)"
    >
      全部
    </el-tag>
    <el-tag
      v-for="cat in categories"
      :key="cat.id"
      :type="currentCategory === cat.id ? '' : 'info'"
      class="category-tag"
      @click="$emit('select', cat.id)"
    >
      {{ cat.name }}
    </el-tag>
  </div>
</template>

<script>
export default {
  name: 'CategoryTags',
  props: {
    categories: {
      type: Array,
      default: () => []
    },
    currentCategory: {
      type: [Number, String],
      default: null
    }
  },
  emits: ['select']
}
</script>

<style scoped>
.category-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
}
.category-tag {
  cursor: pointer;
  user-select: none;
}
</style>
