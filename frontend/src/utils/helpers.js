export function formatDate(dateStr) {
  if (!dateStr) return ''
  const date = new Date(dateStr)
  return date.toLocaleDateString('zh-CN')
}

export function formatDateTime(dateStr) {
  if (!dateStr) return ''
  const date = new Date(dateStr)
  return date.toLocaleString('zh-CN')
}

export function getAvatarUrl(avatar) {
  if (avatar && avatar.trim() !== '') {
    return avatar
  }
  return '/images/default-avatar.png'
}

export function generateSummary(content, length = 200) {
  if (!content) return ''
  const text = content.replace(/[#*`\[\]()>!]/g, '').replace(/\n/g, ' ').trim()
  if (text.length <= length) return text
  return text.substring(0, length) + '...'
}
