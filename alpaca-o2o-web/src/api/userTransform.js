const CATEGORY_SUBTITLE_MAP = {
  cleaning: '日常保洁、深度清洁、开荒保洁',
  appliance_cleaning: '空调、冰箱、洗衣机、油烟机清洗',
  repair: '水电、灯具、门锁、卫浴维修',
  moving: '同城搬家、小件搬运、家具运输',
  maternity: '月嫂、育儿嫂、母婴护理',
  pipe: '厨房、卫生间、马桶、地漏疏通',
  installation: '家具、灯具、窗帘、置物架安装',
  elderly_care: '陪诊陪护、日常照料、老人陪护',
}

const CATEGORY_ICON_MAP = {
  cleaning: '洁',
  appliance_cleaning: '洗',
  repair: '修',
  moving: '搬',
  maternity: '育',
  pipe: '通',
  installation: '装',
  elderly_care: '护',
}

const OPTION_LABEL_MAP = {
  cleanType: '清洁类型',
  houseArea: '房屋面积',
  needGlass: '是否需要擦玻璃',
  needKitchen: '是否需要厨房深度清洁',
  applianceType: '家电类型',
  quantity: '数量',
  needDisassembly: '是否需要拆机清洗',
  repairType: '维修类型',
  faultDesc: '故障描述',
  urgency: '紧急程度',
  movingType: '搬家类型',
  fromAddress: '起始地址',
  toAddress: '目的地址',
  elevator: '电梯情况',
  floor: '搬运楼层',
  maternityType: '服务类型',
  period: '服务周期',
  babyAge: '宝宝月龄',
  pipePosition: '疏通位置',
  severity: '堵塞程度',
  installationType: '安装类型',
  needDrill: '是否需要打孔',
  careType: '陪护类型',
  duration: '服务时长',
  needCooking: '是否需要做饭',
  needMedical: '是否需要陪同就医',
}

function toArray(value) {
  if (Array.isArray(value)) return value
  if (!value) return []
  return [value]
}

function safeNumber(value, fallback = 0) {
  const num = Number(value)
  return Number.isFinite(num) ? num : fallback
}

function dedupeRepeatedAddress(value) {
  const text = String(value || '').trim().replace(/\s+/g, ' ')
  if (!text) return ''

  const parts = text.split(' ').filter(Boolean)
  if (parts.length === 2 && parts[0] === parts[1]) {
    return parts[0]
  }

  const midpoint = Math.floor(text.length / 2)
  if (text.length % 2 === 1 || midpoint === 0) {
    return text
  }

  const left = text.slice(0, midpoint).trim()
  const right = text.slice(midpoint).trim()
  return left && left === right ? left : text
}

function splitAppointment(appointmentTime) {
  if (!appointmentTime) {
    return { appointmentDate: '', appointmentTimeRange: '' }
  }
  const text = String(appointmentTime).replace('T', ' ')
  const [datePart, timePart = ''] = text.split(' ')
  const [hourText = '00'] = timePart.split(':')
  const hour = Number(hourText)
  if (!Number.isFinite(hour)) {
    return { appointmentDate: datePart, appointmentTimeRange: '' }
  }
  const startHour = String(hour).padStart(2, '0')
  const endHour = String(Math.min(hour + 2, 23)).padStart(2, '0')
  return {
    appointmentDate: datePart,
    appointmentTimeRange: `${startHour}:00 - ${endHour}:00`,
  }
}

export function normalizeProfile(profile) {
  if (!profile) return null
  return {
    ...profile,
    nickname: profile.nickname || profile.username || '',
  }
}

export function normalizeCategory(item) {
  return {
    id: item.id,
    categoryType: item.code,
    categoryName: item.name,
    icon: item.icon,
    image: item.image,
    subtitle: item.description || CATEGORY_SUBTITLE_MAP[item.code] || '',
    iconText: CATEGORY_ICON_MAP[item.code] || item.name?.slice(0, 1) || '',
  }
}

export function normalizeServiceCard(item) {
  return {
    id: item.id,
    serviceName: item.serviceName || item.name,
    name: item.name || item.serviceName,
    categoryName: item.categoryName,
    categoryType: item.categoryType,
    coverImage: item.coverImage,
    price: safeNumber(item.price),
    originalPrice: safeNumber(item.originalPrice),
    score: safeNumber(item.score),
    sales: safeNumber(item.sales),
    distance: safeNumber(item.distance),
    shopName: item.shopName || '',
    description: item.description || '',
    tags: toArray(item.tags),
  }
}

export function normalizeReview(item) {
  return {
    ...item,
    createTime: item.createTime || '',
    score: safeNumber(item.score),
    attitudeScore: safeNumber(item.attitudeScore),
    qualityScore: safeNumber(item.qualityScore),
    punctualScore: safeNumber(item.punctualScore),
  }
}

export function normalizeShop(detail) {
  if (!detail) return null
  return {
    ...detail,
    coverImage: detail.cover || detail.coverImage,
    mainServices: Array.isArray(detail.mainServices) ? detail.mainServices.join('、') : detail.mainServices,
    location: {
      address: detail.address,
      lng: detail.longitude,
      lat: detail.latitude,
    },
    services: (detail.services || []).map(normalizeServiceCard),
    reviews: (detail.reviews || []).map(normalizeReview),
  }
}

export function normalizeServiceDetail(detail, relatedServices = []) {
  if (!detail) return null
  const serviceInfo = detail.serviceInfo || {}
  const shopInfo = detail.shopInfo || serviceInfo.shop || {}
  const shop = {
    id: shopInfo.id,
    shopName: shopInfo.shopName,
    logo: shopInfo.logo,
    coverImage: shopInfo.coverImage || shopInfo.cover,
    description: shopInfo.description,
    phone: shopInfo.phone,
    address: shopInfo.address,
    lng: shopInfo.longitude,
    lat: shopInfo.latitude,
    serviceArea: shopInfo.serviceArea,
    businessHours: shopInfo.businessHours,
    mainServices: shopInfo.mainServices,
    score: shopInfo.score,
    status: shopInfo.status,
  }

  return {
    id: serviceInfo.id,
    serviceName: serviceInfo.serviceName || serviceInfo.name,
    name: serviceInfo.name || serviceInfo.serviceName,
    categoryName: serviceInfo.categoryName,
    categoryType: serviceInfo.categoryType,
    coverImage: serviceInfo.coverImage,
    price: safeNumber(serviceInfo.price),
    originalPrice: safeNumber(serviceInfo.originalPrice),
    duration: serviceInfo.duration || '',
    serviceArea: serviceInfo.serviceArea || '',
    description: serviceInfo.description || '',
    detail: serviceInfo.detail || '',
    tags: toArray(serviceInfo.tags),
    score: safeNumber(serviceInfo.score),
    sales: safeNumber(serviceInfo.sales),
    distance: safeNumber(serviceInfo.distance),
    couponText: serviceInfo.couponText || '',
    processList: toArray(serviceInfo.processList),
    guaranteeList: toArray(serviceInfo.guaranteeList),
    noticeList: toArray(serviceInfo.noticeList),
    reviewCount: safeNumber(serviceInfo.reviewCount, (detail.reviews || []).length),
    reviews: (detail.reviews || []).map(normalizeReview),
    optionConfigs: detail.optionConfigs || [],
    shop,
    relatedServices: relatedServices
      .map(normalizeServiceCard)
      .filter((item) => item.id !== serviceInfo.id),
  }
}

export function normalizeAddress(item) {
  const fullAddress = item.fullAddress || [item.area, item.detail, item.doorNo].filter(Boolean).join(' ')
  return {
    id: item.id,
    tag: item.tag || (item.isDefault ? '家' : '地址'),
    contactName: item.contactName,
    contactPhone: item.contactPhone,
    province: '',
    city: '',
    district: item.area || '',
    detailAddress: item.detail || '',
    fullAddress,
    lng: item.longitude,
    lat: item.latitude,
    isDefault: Boolean(item.isDefault),
    area: item.area,
    detail: item.detail,
    doorNo: item.doorNo,
  }
}

const SCOPE_LABELS = {
  all: '全平台通用',
  cleaning: '家政保洁',
  appliance_cleaning: '家电清洗',
  repair: '上门维修',
  moving: '搬家服务',
  maternity: '月嫂育儿',
  pipe: '管道疏通',
  installation: '家具安装',
  elderly_care: '老人陪护',
}

export function normalizeCoupon(item) {
  const scope = item.applyCategory === 'all' ? 'all' : (item.applyCategory || item.serviceScope || 'all')
  return {
    ...item,
    id: item.userCouponId || item.id,
    couponId: item.id,
    userCouponId: item.userCouponId || item.id,
    title: item.name || item.title,
    threshold: safeNumber(item.conditionAmount || item.threshold),
    serviceScope: SCOPE_LABELS[scope] || scope,
    validStart: (item.startTime || item.validStart || '').toString().slice(0, 10),
    validEnd: (item.endTime || item.validEnd || '').toString().slice(0, 10),
    amount: safeNumber(item.amount),
  }
}

export function normalizeOrderSummary(item) {
  const { appointmentDate, appointmentTimeRange } = splitAppointment(item.appointmentTime)
  return {
    ...item,
    serviceName: item.serviceName,
    categoryType: item.categoryType,
    categoryName: item.categoryName,
    coverImage: item.coverImage,
    shopName: item.shopName,
    serviceAddress: dedupeRepeatedAddress(item.serviceAddress),
    appointmentDate,
    appointmentTimeRange,
    amount: safeNumber(item.amount),
    discountAmount: safeNumber(item.couponAmount),
    payAmount: safeNumber(item.payAmount),
    timeline: item.timeline || [],
  }
}

export function normalizeOrderDetail(detail) {
  if (!detail) return null
  const orderInfo = detail.orderInfo || {}
  const { appointmentDate, appointmentTimeRange } = splitAppointment(orderInfo.appointmentTime)
  return {
    ...orderInfo,
    serviceAddress: dedupeRepeatedAddress(orderInfo.serviceAddress),
    appointmentDate,
    appointmentTimeRange,
    amount: safeNumber(orderInfo.amount),
    discountAmount: safeNumber(orderInfo.discountAmount),
    couponAmount: safeNumber(orderInfo.couponAmount),
    platformDiscount: safeNumber(orderInfo.platformDiscount),
    payAmount: safeNumber(orderInfo.payAmount),
    coverImage: orderInfo.serviceImage || orderInfo.coverImage,
    timeline: detail.timeline || [],
    paymentInfo: detail.paymentInfo || {},
    review: detail.review ? normalizeReview(detail.review) : null,
    serviceOptions: detail.serviceOptions || [],
  }
}

export function normalizeChatPayload(data) {
  return {
    shop: data.shop,
    quickQuestions: data.quickQuestions || [],
    messages: (data.messages || []).map((item) => ({
      ...item,
      time: item.createTime ? String(item.createTime).replace('T', ' ') : '',
    })),
  }
}

export function normalizeMapLocation(item) {
  return {
    id: item.id,
    name: item.name,
    fullAddress: item.fullAddress,
    lng: safeNumber(item.lng),
    lat: safeNumber(item.lat),
  }
}

export function buildOrderCreatePayload(payload) {
  const [startTime = '09:00'] = String(payload.appointmentTimeRange || '').split(' - ')
  return {
    serviceId: payload.serviceId,
    addressId: payload.address?.id || payload.addressId,
    appointmentTime: `${payload.appointmentDate} ${startTime}:00`,
    remark: payload.remark || '',
    couponId: payload.userCouponId || null,
    serviceOptions: Object.entries(payload.serviceOptions || {})
      .filter(([, value]) => value !== undefined && value !== null && String(value).trim() !== '')
      .map(([key, value]) => ({
        optionKey: key,
        optionLabel: OPTION_LABEL_MAP[key] || key,
        optionValue: String(value),
      })),
  }
}
