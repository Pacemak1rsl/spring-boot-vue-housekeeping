import { createApp } from 'vue'
import { createPinia } from 'pinia'
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
import App from './App.vue'
import router from './router'
import './assets/styles/variables.css'
import './assets/styles/common.css'
import './assets/styles/admin-common.css'
import './assets/styles/merchant-common.css'
import './assets/styles/responsive.css'

const app = createApp(App)

app.use(createPinia())
app.use(router)
app.use(ElementPlus)
app.mount('#app')
