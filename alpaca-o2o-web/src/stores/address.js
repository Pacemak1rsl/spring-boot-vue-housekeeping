import { ref } from 'vue'
import { defineStore } from 'pinia'
import { deleteAddress, getAddresses, saveAddress, setDefaultAddress } from '@/api/address'

export const useAddressStore = defineStore('address', () => {
  const addresses = ref([])

  async function loadAddresses() {
    addresses.value = await getAddresses()
    return addresses.value
  }

  async function save(payload) {
    addresses.value = await saveAddress(payload)
    return addresses.value
  }

  async function remove(addressId) {
    addresses.value = await deleteAddress(addressId)
    return addresses.value
  }

  async function makeDefault(addressId) {
    addresses.value = await setDefaultAddress(addressId)
    return addresses.value
  }

  return {
    addresses,
    loadAddresses,
    save,
    remove,
    makeDefault,
  }
})
