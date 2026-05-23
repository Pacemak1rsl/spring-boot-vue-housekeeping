<script setup>
import { reactive, watch } from 'vue'

const props = defineProps({
  categoryType: {
    type: String,
    required: true,
  },
  modelValue: {
    type: Object,
    default: () => ({}),
  },
})

const emit = defineEmits(['update:modelValue'])

const optionMap = {
  cleaning: [
    { key: 'cleanType', label: '清洁类型', type: 'select', options: ['日常保洁', '深度保洁', '开荒保洁'] },
    { key: 'houseArea', label: '房屋面积', type: 'select', options: ['60㎡以下', '60-100㎡', '100-150㎡', '150㎡以上'] },
    { key: 'needGlass', label: '是否需要擦玻璃', type: 'radio', options: ['是', '否'] },
    { key: 'needKitchen', label: '是否需要厨房深度清洁', type: 'radio', options: ['是', '否'] },
  ],
  appliance_cleaning: [
    { key: 'applianceType', label: '家电类型', type: 'select', options: ['空调', '油烟机', '冰箱', '洗衣机'] },
    { key: 'quantity', label: '清洗数量', type: 'select', options: ['1 台', '2 台', '3 台', '4 台及以上'] },
    { key: 'needDisassembly', label: '是否需要拆机清洗', type: 'radio', options: ['是', '否'] },
  ],
  repair: [
    { key: 'repairType', label: '维修类型', type: 'select', options: ['水电维修', '灯具维修', '门锁维修', '卫浴维修'] },
    { key: 'faultDesc', label: '故障描述', type: 'textarea' },
    { key: 'urgency', label: '是否紧急', type: 'radio', options: ['普通', '加急'] },
  ],
  moving: [
    { key: 'movingType', label: '搬家类型', type: 'select', options: ['小件搬运', '同城搬家', '家具搬运'] },
    { key: 'fromAddress', label: '起始地址', type: 'input' },
    { key: 'toAddress', label: '目的地址', type: 'input' },
    { key: 'elevator', label: '是否有电梯', type: 'select', options: ['两边都有', '起点无', '终点无', '都没有'] },
    { key: 'floor', label: '搬运楼层', type: 'input' },
  ],
  maternity: [
    { key: 'maternityType', label: '服务类型', type: 'select', options: ['月嫂', '育儿嫂', '母婴护理'] },
    { key: 'period', label: '服务周期', type: 'select', options: ['7 天', '15 天', '26 天', '30 天'] },
    { key: 'babyAge', label: '宝宝月龄', type: 'select', options: ['未出生', '0-3 个月', '3-6 个月', '6 个月以上'] },
  ],
  pipe: [
    { key: 'pipePosition', label: '疏通位置', type: 'select', options: ['厨房', '卫生间', '马桶', '地漏', '阳台'] },
    { key: 'severity', label: '堵塞程度', type: 'select', options: ['轻微', '中等', '严重'] },
    { key: 'urgency', label: '是否紧急', type: 'radio', options: ['普通', '加急'] },
  ],
  installation: [
    { key: 'installationType', label: '安装类型', type: 'select', options: ['家具', '灯具', '窗帘', '置物架'] },
    { key: 'quantity', label: '安装数量', type: 'select', options: ['1 件', '2 件', '3 件', '4 件及以上'] },
    { key: 'needDrill', label: '是否需要打孔', type: 'radio', options: ['是', '否'] },
  ],
  elderly_care: [
    { key: 'careType', label: '陪护类型', type: 'select', options: ['日常陪护', '陪诊服务', '康复陪护'] },
    { key: 'duration', label: '服务时长', type: 'select', options: ['半天', '全天', '3 天', '7 天'] },
    { key: 'needCooking', label: '是否需要做饭', type: 'radio', options: ['是', '否'] },
    { key: 'needMedical', label: '是否需要陪同就医', type: 'radio', options: ['是', '否'] },
  ],
}

const formState = reactive({})

watch(
  () => [props.categoryType, props.modelValue],
  () => {
    Object.assign(formState, props.modelValue || {})
  },
  { immediate: true, deep: true },
)

watch(
  formState,
  () => {
    emit('update:modelValue', { ...formState })
  },
  { deep: true },
)

function fields() {
  return optionMap[props.categoryType] || []
}
</script>

<template>
  <div class="service-option-form">
    <el-form-item v-for="field in fields()" :key="field.key" :label="field.label">
      <el-select v-if="field.type === 'select'" v-model="formState[field.key]" placeholder="请选择">
        <el-option v-for="item in field.options" :key="item" :label="item" :value="item" />
      </el-select>

      <el-radio-group v-else-if="field.type === 'radio'" v-model="formState[field.key]">
        <el-radio-button v-for="item in field.options" :key="item" :label="item">{{ item }}</el-radio-button>
      </el-radio-group>

      <el-input v-else-if="field.type === 'input'" v-model="formState[field.key]" />
      <el-input v-else type="textarea" :rows="3" v-model="formState[field.key]" />
    </el-form-item>
  </div>
</template>
