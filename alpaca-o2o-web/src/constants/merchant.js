export const MERCHANT_MENU_ITEMS = [
  { label: '\u6570\u636e\u6982\u89c8', path: '/merchant/dashboard', icon: 'DataAnalysis' },
  { label: '\u5e97\u94fa\u7ba1\u7406', path: '/merchant/shop', icon: 'Shop' },
  { label: '\u670d\u52a1\u7ba1\u7406', path: '/merchant/services', icon: 'Grid' },
  { label: '\u8ba2\u5355\u5904\u7406', path: '/merchant/orders', icon: 'Tickets' },
  { label: '\u4f18\u60e0\u5238\u7ba1\u7406', path: '/merchant/coupons', icon: 'Postcard' },
  { label: '\u8bc4\u4ef7\u7ba1\u7406', path: '/merchant/reviews', icon: 'ChatDotRound' },
  { label: '\u5728\u7ebf\u54a8\u8be2', path: '/merchant/chat', icon: 'ChatLineRound' },
  { label: '\u6570\u636e\u7edf\u8ba1', path: '/merchant/statistics', icon: 'TrendCharts' },
  { label: '\u8d26\u53f7\u8bbe\u7f6e', path: '/merchant/account', icon: 'Setting' },
]

export const SERVICE_CATEGORIES = [
  { value: 'cleaning', label: '\u5bb6\u653f\u4fdd\u6d01' },
  { value: 'appliance_cleaning', label: '\u5bb6\u7535\u6e05\u6d17' },
  { value: 'repair', label: '\u4e0a\u95e8\u7ef4\u4fee' },
  { value: 'moving', label: '\u642c\u5bb6\u670d\u52a1' },
  { value: 'maternity', label: '\u6708\u5ac2\u80b2\u513f' },
  { value: 'pipe', label: '\u7ba1\u9053\u758f\u901a' },
  { value: 'installation', label: '\u5bb6\u5177\u5b89\u88c5' },
  { value: 'elderly_care', label: '\u8001\u4eba\u966a\u62a4' },
]

export const SERVICE_CATEGORY_MAP = Object.fromEntries(
  SERVICE_CATEGORIES.map((item) => [item.value, item.label]),
)

export const SERVICE_STATUS_OPTIONS = [
  { value: 'draft', label: '\u8349\u7a3f' },
  { value: 'pending_review', label: '\u5f85\u5ba1\u6838' },
  { value: 'online', label: '\u5df2\u4e0a\u67b6' },
  { value: 'offline', label: '\u5df2\u4e0b\u67b6' },
  { value: 'rejected', label: '\u5ba1\u6838\u4e0d\u901a\u8fc7' },
]

export const SERVICE_STATUS_MAP = Object.fromEntries(
  SERVICE_STATUS_OPTIONS.map((item) => [item.value, item.label]),
)

export const ORDER_STATUS_OPTIONS = [
  { value: 'pending_accept', label: '\u5f85\u63a5\u5355' },
  { value: 'in_service', label: '\u670d\u52a1\u4e2d' },
  { value: 'pending_review', label: '\u5f85\u8bc4\u4ef7' },
  { value: 'reviewed', label: '\u5df2\u8bc4\u4ef7' },
  { value: 'canceled', label: '\u5df2\u53d6\u6d88' },
  { value: 'refunding', label: '\u9000\u6b3e\u4e2d' },
  { value: 'refunded', label: '\u5df2\u9000\u6b3e' },
]

export const ORDER_STATUS_MAP = Object.fromEntries(
  ORDER_STATUS_OPTIONS.map((item) => [item.value, item.label]),
)

export const COUPON_STATUS_OPTIONS = [
  { value: 'active', label: '\u5df2\u4e0a\u67b6' },
  { value: 'disabled', label: '\u5df2\u4e0b\u67b6' },
  { value: 'ended', label: '\u5df2\u8fc7\u671f' },
]

export const COUPON_STATUS_MAP = Object.fromEntries(
  COUPON_STATUS_OPTIONS.map((item) => [item.value, item.label]),
)

export const SHOP_STATUS_OPTIONS = [
  { value: 'open', label: '\u8425\u4e1a\u4e2d' },
  { value: 'paused', label: '\u6682\u505c\u8425\u4e1a' },
]

export const SHOP_STATUS_MAP = Object.fromEntries(
  SHOP_STATUS_OPTIONS.map((item) => [item.value, item.label]),
)

export const SERVICE_OPTION_SCHEMAS = {
  cleaning: [
    { key: 'cleanType', label: '\u6e05\u6d01\u7c7b\u578b', type: 'select', options: ['\u65e5\u5e38\u4fdd\u6d01', '\u6df1\u5ea6\u4fdd\u6d01', '\u5f00\u8352\u4fdd\u6d01'] },
    { key: 'houseArea', label: '\u623f\u5c4b\u9762\u79ef', type: 'select', options: ['60\u5e73\u4ee5\u4e0b', '60-100\u5e73', '100-150\u5e73', '150\u5e73\u4ee5\u4e0a'] },
    { key: 'supportGlass', label: '\u662f\u5426\u652f\u6301\u64e6\u73bb\u7483', type: 'radio', options: ['\u652f\u6301', '\u4e0d\u652f\u6301'] },
    { key: 'supportKitchen', label: '\u662f\u5426\u652f\u6301\u53a8\u623f\u6df1\u5ea6\u6e05\u6d01', type: 'radio', options: ['\u652f\u6301', '\u4e0d\u652f\u6301'] },
  ],
  appliance_cleaning: [
    { key: 'applianceType', label: '\u5bb6\u7535\u7c7b\u578b', type: 'select', options: ['\u7a7a\u8c03', '\u6cb9\u70df\u673a', '\u51b0\u7bb1', '\u6d17\u8863\u673a'] },
    { key: 'cleanCount', label: '\u6e05\u6d17\u6570\u91cf', type: 'select', options: ['1\u53f0', '2\u53f0', '3\u53f0', '4\u53f0\u53ca\u4ee5\u4e0a'] },
    { key: 'supportDisassembly', label: '\u662f\u5426\u652f\u6301\u62c6\u673a\u6e05\u6d17', type: 'radio', options: ['\u652f\u6301', '\u4e0d\u652f\u6301'] },
  ],
  repair: [
    { key: 'repairType', label: '\u7ef4\u4fee\u7c7b\u578b', type: 'select', options: ['\u6c34\u7535\u7ef4\u4fee', '\u706f\u5177\u7ef4\u4fee', '\u95e8\u9501\u7ef4\u4fee', '\u536b\u6d74\u7ef4\u4fee'] },
    { key: 'faultDesc', label: '\u6545\u969c\u63cf\u8ff0', type: 'textarea', placeholder: '\u8bf7\u8f93\u5165\u6545\u969c\u63cf\u8ff0\u793a\u4f8b\uff0c\u4f8b\u5982\u53a8\u623f\u63d2\u5ea7\u8df3\u95f8\u3002' },
    { key: 'urgency', label: '\u7d27\u6025\u7a0b\u5ea6', type: 'select', options: ['\u666e\u901a', '\u52a0\u6025'] },
  ],
  moving: [
    { key: 'movingType', label: '\u642c\u5bb6\u7c7b\u578b', type: 'select', options: ['\u540c\u57ce\u642c\u5bb6', '\u529e\u516c\u5ba4\u642c\u8fc1', '\u5bb6\u5177\u642c\u8fd0'] },
    { key: 'hasElevator', label: '\u662f\u5426\u6709\u7535\u68af', type: 'radio', options: ['\u6709\u7535\u68af', '\u65e0\u7535\u68af'] },
    { key: 'floorLevel', label: '\u642c\u8fd0\u697c\u5c42', type: 'input', placeholder: '\u4f8b\u5982 6 \u5c42' },
  ],
  maternity: [
    { key: 'serviceType', label: '\u670d\u52a1\u7c7b\u578b', type: 'select', options: ['\u6708\u5ac2', '\u80b2\u513f\u5ac2', '\u4ea7\u540e\u62a4\u7406'] },
    { key: 'serviceCycle', label: '\u670d\u52a1\u5468\u671f', type: 'select', options: ['7\u5929', '15\u5929', '26\u5929', '30\u5929'] },
    { key: 'babyMonthAge', label: '\u5b9d\u5b9d\u6708\u9f84', type: 'select', options: ['\u672a\u51fa\u751f', '0-3\u4e2a\u6708', '3-6\u4e2a\u6708', '6\u4e2a\u6708\u4ee5\u4e0a'] },
  ],
  pipe: [
    { key: 'pipePosition', label: '\u758f\u901a\u4f4d\u7f6e', type: 'select', options: ['\u53a8\u623f', '\u536b\u751f\u95f4', '\u9a6c\u6876', '\u5730\u6f0f', '\u9633\u53f0'] },
    { key: 'blockLevel', label: '\u5835\u585e\u7a0b\u5ea6', type: 'select', options: ['\u8f7b\u5fae', '\u4e2d\u7b49', '\u4e25\u91cd'] },
    { key: 'urgency', label: '\u7d27\u6025\u7a0b\u5ea6', type: 'select', options: ['\u666e\u901a', '\u52a0\u6025'] },
  ],
  installation: [
    { key: 'installationType', label: '\u5b89\u88c5\u7c7b\u578b', type: 'select', options: ['\u5bb6\u5177', '\u706f\u5177', '\u7a97\u5e18', '\u7f6e\u7269\u67b6'] },
    { key: 'installCount', label: '\u5b89\u88c5\u6570\u91cf', type: 'select', options: ['1\u4ef6', '2\u4ef6', '3\u4ef6', '4\u4ef6\u53ca\u4ee5\u4e0a'] },
    { key: 'needDrill', label: '\u662f\u5426\u6253\u5b54', type: 'radio', options: ['\u9700\u8981', '\u4e0d\u9700\u8981'] },
  ],
  elderly_care: [
    { key: 'careType', label: '\u966a\u62a4\u7c7b\u578b', type: 'select', options: ['\u65e5\u5e38\u966a\u62a4', '\u966a\u540c\u5c31\u533b', '\u5eb7\u590d\u966a\u62a4'] },
    { key: 'serviceDuration', label: '\u670d\u52a1\u65f6\u957f', type: 'select', options: ['\u534a\u5929', '\u5168\u5929', '3\u5929', '7\u5929'] },
    { key: 'supportCooking', label: '\u662f\u5426\u505a\u996d', type: 'radio', options: ['\u652f\u6301', '\u4e0d\u652f\u6301'] },
    { key: 'supportMedical', label: '\u662f\u5426\u966a\u540c\u5c31\u533b', type: 'radio', options: ['\u652f\u6301', '\u4e0d\u652f\u6301'] },
  ],
}

export const SERVICE_OPTION_LABEL_MAP = Object.fromEntries(
  Object.values(SERVICE_OPTION_SCHEMAS)
    .flat()
    .map((item) => [item.key, item.label]),
)

export function resolveServiceDisplayStatus(service = {}) {
  if (service.reviewStatus === 'draft') return 'draft'
  if (service.reviewStatus === 'pending_review') return 'pending_review'
  if (service.reviewStatus === 'rejected') return 'rejected'
  if (service.saleStatus === 'online') return 'online'
  return 'offline'
}

export function formatServiceOptions(serviceOptions = {}) {
  return Object.entries(serviceOptions).map(([key, value]) => ({
    key,
    label: SERVICE_OPTION_LABEL_MAP[key] || key,
    value,
  }))
}
