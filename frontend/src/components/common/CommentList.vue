<template>
  <div class="comment-list">
    <h4 class="comment-section-title">
      <i class="fas fa-comments"></i> 评论 ({{ comments.length }})
    </h4>

    <!-- 评论输入区 -->
    <div v-if="currentUser" class="comment-input-area">
      <el-input
        v-model="newComment"
        type="textarea"
        :rows="3"
        placeholder="写下你的评论..."
      />
      <div class="comment-input-actions">
        <el-button type="primary" size="small" @click="submitComment" :disabled="!newComment.trim()">
          发表评论
        </el-button>
      </div>
    </div>
    <div v-else class="login-prompt">
      <i class="fas fa-lock"></i> 登录后评论
    </div>

    <!-- 评论列表 -->
    <div v-if="comments.length > 0" class="comments-container">
      <CommentItem
        v-for="comment in comments"
        :key="comment.id"
        :comment="comment"
        :currentUser="currentUser"
        @like="handleLike"
        @reply="handleReply"
        @refresh="loadComments"
      />
    </div>
    <EmptyState v-else icon="fa-comment-dots" message="暂无评论，快来抢沙发吧~" />
  </div>
</template>

<script>
import * as commentApi from '@/api/comment'
import CommentItem from './CommentItem.vue'
import EmptyState from './EmptyState.vue'

export default {
  name: 'CommentList',
  components: { CommentItem, EmptyState },
  props: {
    targetType: {
      type: String,
      required: true,
      validator: (val) => ['article', 'activity'].includes(val)
    },
    targetId: {
      type: [Number, String],
      required: true
    }
  },
  data() {
    return {
      comments: [],
      newComment: ''
    }
  },
  computed: {
    currentUser() {
      return this.$store.state.currentUser
    }
  },
  mounted() {
    this.loadComments()
  },
  methods: {
    async loadComments() {
      try {
        if (this.targetType === 'article') {
          this.comments = await commentApi.listByArticle(this.targetId)
        } else {
          this.comments = await commentApi.listByActivity(this.targetId)
        }
      } catch (e) {
        this.$message.error('加载评论失败')
      }
    },
    async submitComment() {
      if (!this.newComment.trim()) return
      try {
        await commentApi.create({
          [this.targetType === 'article' ? 'articleId' : 'activityId']: this.targetId,
          content: this.newComment.trim()
        })
        this.newComment = ''
        this.$message.success('评论成功')
        this.loadComments()
      } catch (e) {
        this.$message.error('评论失败')
      }
    },
    handleLike(commentId, isLiked) {
      // 传递到父组件处理或本地处理
    },
    handleReply(commentId, parentUsername) {
      // 传递到父组件处理或本地处理
    }
  }
}
</script>

<style scoped>
.comment-list {
  margin-top: 20px;
}
.comment-section-title {
  font-size: 16px;
  font-weight: 600;
  margin-bottom: 16px;
  color: #333;
}
.comment-input-area {
  margin-bottom: 20px;
}
.comment-input-actions {
  margin-top: 10px;
  text-align: right;
}
.login-prompt {
  text-align: center;
  padding: 16px;
  background: #f5f5f5;
  border-radius: 8px;
  color: #999;
  margin-bottom: 20px;
}
.comments-container {
  margin-top: 10px;
}
</style>
