/**
 * 验证工具函数
 */

/**
 * 判断是否为外部链接
 * @param {string} path
 * @returns {Boolean}
 */
export function isExternal(path) {
  return /^(https?:|mailto:|tel:)/.test(path)
}

/**
 * 验证邮箱格式
 * @param {string} email
 * @returns {Boolean}
 */
export function isValidEmail(email) {
  const reg = /^[^\s@]+@[^\s@]+\.[^\s@]+$/
  return reg.test(email)
}

/**
 * 验证手机号格式
 * @param {string} phone
 * @returns {Boolean}
 */
export function isValidPhone(phone) {
  const reg = /^1[3-9]\d{9}$/
  return reg.test(phone)
}

/**
 * 验证用户名格式
 * @param {string} username
 * @returns {Boolean}
 */
export function isValidUsername(username) {
  const reg = /^[a-zA-Z0-9_]{3,20}$/
  return reg.test(username)
}

/**
 * 验证密码强度
 * @param {string} password
 * @returns {Boolean}
 */
export function isValidPassword(password) {
  // 至少8位，包含字母和数字
  const reg = /^(?=.*[A-Za-z])(?=.*\d)[A-Za-z\d@$!%*#?&]{8,}$/
  return reg.test(password)
}

/**
 * 验证URL格式
 * @param {string} url
 * @returns {Boolean}
 */
export function isValidURL(url) {
  const reg = /^(https?|ftp):\/\/[^\s/$.?#].[^\s]*$/i
  return reg.test(url)
}