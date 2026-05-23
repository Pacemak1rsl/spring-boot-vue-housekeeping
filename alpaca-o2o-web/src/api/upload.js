import { resolveAssetUrl } from '@/utils/assetUrl'
import { http } from './request'

export async function uploadFile(payload) {
  const file = payload?.file || payload
  if (!(file instanceof Blob)) {
    throw new Error('未获取到可上传的文件')
  }

  const formData = new FormData()
  formData.append('file', file, file.name || 'upload-file')
  const response = await http({
    url: '/common/upload',
    method: 'post',
    data: formData,
  })
  return {
    ...response.data,
    url: resolveAssetUrl(response.data?.url),
  }
}
