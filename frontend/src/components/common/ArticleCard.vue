<template>
  <div v-if="article" class="article-item content-card" @click="$emit('click', article)">
    <h3 class="article-title">{{ article.title }}</h3>
    <p class="article-summary" style="color: #999; margin-bottom: 12px;">{{ summary }}</p>
    <div class="article-meta">
      <span><i class="fas fa-user"></i> {{ article.authorNickname || article.author?.nickname || '匿名' }}</span>
      <span><i class="fas fa-eye"></i> {{ article.viewCount || 0 }}</span>
      <span><i class="fas fa-heart"></i> {{ article.likeCount || 0 }}</span>
      <span><i class="fas fa-comment"></i> {{ article.commentCount || 0 }}</span>
      <span><i class="fas fa-clock"></i> {{ formattedTime }}</span>
      <el-tag v-if="article.categoryName" size="mini" class="tag">{{ article.categoryName }}</el-tag>
    </div>
  </div>
  <EmptyState v-else icon="fa-inbox" message="暂无文章" />
</template>

<script>
import { formatDateTime, generateSummary } from '@/utils/helpers'
import EmptyState from './EmptyState.vue'

export default {
  name: 'ArticleCard',
  components: { EmptyState },
  props: {
    article: {
      type: Object,
      default: null
    }
  },
  emits: ['click'],
  computed: {
    summary() {
      if (!this.article) return ''
      return generateSummary(this.article.summary || this.article.content || '', 150)
    },
    formattedTime() {
      if (!this.article) return ''
      return formatDateTime(this.article.createTime)
    }
  }
}
</script>

<style scoped>
.article-item {
  cursor: pointer;
  transition: all 0.3s ease;
  padding: 20px;
  margin-bottom: 16px;
}
.article-item:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}
.article-title {
  font-size: 18px;
  font-weight: 600;
  margin-bottom: 8px;
  color: #333;
}
.article-meta {
  display: flex;
  align-items: center;
  gap: 16px;
  flex-wrap: wrap;
  font-size: 13px;
  color: #999;
}
.article-meta span {
  display: inline-flex;
  align-items: center;
  gap: 4px;
}
</style>
