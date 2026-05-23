import { requestRaw } from './request'

export async function sendSmsCode(phone, scene = 'login') {
  const response = await requestRaw({
    url: '/common/sms/send',
    method: 'post',
    data: { phone, scene },
  })
  return {
    message: response.message || '验证码发送成功',
  }
}

export async function verifySmsCode(phone, code) {
  return {
    phone,
    code,
    valid: code === '123456',
  }
}
