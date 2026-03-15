import axios from 'axios'
import toolUtil from '@/utils/toolUtil'
import config from '@/utils/config'
import { ElMessage } from 'element-plus'

const http = axios.create({
    timeout: 1000 * 86400,
    withCredentials: true,
    baseURL: process.env.VUE_APP_BASE_API,
    headers: {
        'Content-Type': 'application/json; charset=utf-8'
    }
})
// 请求拦截
http.interceptors.request.use(config => {
    config.headers['Token'] = toolUtil.storageGet('frontToken') // 请求头带上token
    return config
}, error => {
    return Promise.reject(error)
})
// 响应拦截
http.interceptors.response.use(response => {
    if (response.data && response.data.code == 401) { // 401, token 失效
		toolUtil.storageClear()
		toolUtil.storageSet('toPath',window.history.state.current)
		ElMessage.error({
            message:response.data.msg,
            grouping:true,
            repeatNum:-99,
        })
		// 动态导入 router 避免循环依赖
		import('../router/index').then(routerModule => {
			routerModule.default.push('/login')
		})
		return Promise.reject(response)
    }
	else if(response.data && response.data.code == 0){
		return response
	}else{
		ElMessage.error({
            message:response.data.msg,
            grouping:true,
            repeatNum:-99,
        })
		return Promise.reject(response)
	}
    
}, error => {
    return Promise.reject(error)
})
export default http