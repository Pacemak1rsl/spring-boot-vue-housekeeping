export const ADMIN_MENU_ITEMS = [
  { label: '数据概览', path: '/admin/dashboard', icon: 'DataAnalysis' },
  { label: '用户管理', path: '/admin/users', icon: 'User' },
  { label: '商家审核', path: '/admin/merchant-audit', icon: 'DocumentChecked' },
  { label: '商家管理', path: '/admin/merchants', icon: 'Shop' },
  { label: '分类管理', path: '/admin/categories', icon: 'CollectionTag' },
  { label: '服务审核', path: '/admin/service-audit', icon: 'Checked' },
  { label: '服务管理', path: '/admin/services', icon: 'Grid' },
  { label: '订单管理', path: '/admin/orders', icon: 'Tickets' },
  { label: '评价反馈', path: '/admin/reviews', icon: 'ChatDotRound' },
  { label: '优惠券', path: '/admin/coupons', icon: 'Postcard' },
  { label: '财务报表', path: '/admin/finance', icon: 'Wallet' },
  { label: '公告管理', path: '/admin/notices', icon: 'Bell' },
  { label: '管理员账号', path: '/admin/accounts', icon: 'Avatar' },
]

export const SERVICE_CATEGORY_OPTIONS = [
  { value: 'cleaning', label: '家政保洁' },
  { value: 'appliance_cleaning', label: '家电清洗' },
  { value: 'repair', label: '上门维修' },
  { value: 'moving', label: '搬家服务' },
  { value: 'maternity', label: '月嫂育儿' },
  { value: 'pipe', label: '管道疏通' },
  { value: 'installation', label: '家具安装' },
  { value: 'elderly_care', label: '老人陪护' },
]

export const SERVICE_CATEGORY_MAP = Object.fromEntries(
  SERVICE_CATEGORY_OPTIONS.map((item) => [item.value, item.label]),
)

export const USER_STATUS_MAP = {
  enabled: '启用中',
  disabled: '已禁用',
}

export const MERCHANT_AUDIT_STATUS_MAP = {
  pending: '待审核',
  approved: '已通过',
  rejected: '已驳回',
}

export const MERCHANT_STATUS_MAP = {
  enabled: '正常经营',
  disabled: '已禁用',
  pending: '待审核',
}

export const CATEGORY_STATUS_MAP = {
  enabled: '启用',
  disabled: '禁用',
}

export const SERVICE_STATUS_MAP = {
  draft: '草稿',
  pending_review: '待审核',
  online: '已上架',
  offline: '已下架',
  rejected: '审核不通过',
}

export const ORDER_STATUS_MAP = {
  pending_payment: '待支付',
  pending_accept: '待接单',
  in_service: '服务中',
  pending_review: '待评价',
  reviewed: '已评价',
  canceled: '已取消',
  refunding: '退款中',
  refunded: '已退款',
  abnormal: '异常订单',
}

export const PAY_STATUS_MAP = {
  unpaid: '未支付',
  paid: '已支付',
  refunding: '退款中',
  refunded: '已退款',
}

export const REVIEW_STATUS_MAP = {
  visible: '展示中',
  hidden: '已隐藏',
}

export const COUPON_STATUS_MAP = {
  active: '已上架',
  disabled: '已下架',
  ended: '已过期',
}

export const NOTICE_POSITION_MAP = {
  user: '用户端',
  merchant: '商家端',
  all: '全部',
}

export const BOOLEAN_STATUS_OPTIONS = [
  { value: true, label: '是' },
  { value: false, label: '否' },
]
