<template>
  <div class="content-card hot-articles-card">
    <h3 class="hot-title">
      <i class="fas fa-fire" style="color: #e74c3c;"></i> 热门文章（综合排序）
    </h3>
    <div v-if="articles && articles.length > 0">
      <div
        v-for="(article, index) in articles"
        :key="article.id"
        class="hot-article-item"
        @click="$emit('select', article.id)"
      >
        <span class="hot-rank" :class="{ 'rank-hot': index < 3 }">#{{ index + 1 }}</span>
        <div class="hot-article-info">
          <span class="hot-article-title">{{ article.title }}</span>
          <div class="hot-article-stats">
            <span><i class="fas fa-eye"></i> {{ article.viewCount || 0 }}</span>
            <span><i class="fas fa-heart"></i> {{ article.likeCount || 0 }}</span>
            <span><i class="fas fa-star"></i> {{ article.collectCount || 0 }}</span>
          </div>
        </div>
      </div>
    </div>
    <EmptyState v-else icon="fa-fire" message="暂无热门文章" />
  </div>
</template>

<script>
import EmptyState from './EmptyState.vue'

export default {
  name: 'HotArticles',
  components: { EmptyState },
  props: {
    articles: {
      type: Array,
      default: () => []
    }
  },
  emits: ['select']
}
</script>

<style scoped>
.hot-articles-card {
  padding: 20px;
}
.hot-title {
  font-size: 16px;
  font-weight: 600;
  margin-bottom: 16px;
  color: #333;
}
.hot-article-item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 10px 0;
  border-bottom: 1px solid #f0f0f0;
  cursor: pointer;
  transition: background 0.2s;
}
.hot-article-item:last-child {
  border-bottom: none;
}
.hot-article-item:hover {
  background: #f9f9f9;
}
.hot-rank {
  font-size: 18px;
  font-weight: 700;
  color: #999;
  min-width: 36px;
  text-align: center;
}
.hot-rank.rank-hot {
  color: #e74c3c;
}
.hot-article-info {
  flex: 1;
  min-width: 0;
}
.hot-article-title {
  display: block;
  font-size: 14px;
  color: #333;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}
.hot-article-stats {
  display: flex;
  gap: 12px;
  font-size: 12px;
  color: #999;
  margin-top: 4px;
}
</style>
