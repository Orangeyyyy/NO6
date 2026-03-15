<template>
	<div class="edit_view" :style='{}'>
        <div class="breadcrumb-wrapper" style="width: 100%;">
            <div class="bread_view">
                <el-breadcrumb separator="Ξ" class="breadcrumb">
                    <el-breadcrumb-item class="first_breadcrumb" :to="{ path: '/' }">首页</el-breadcrumb-item>
                    <el-breadcrumb-item class="second_breadcrumb" v-for="(item,index) in breadList" :key="index">{{item.name}}</el-breadcrumb-item>
                </el-breadcrumb>
            </div>
        </div>
		<el-form ref="formRef" :model="form" class="add_form" label-width="120px" :rules="rules">
			<el-row>
				<el-col :span="12">
					<el-form-item label="通知编号" prop="tongzhibianhao">
						<el-input class="list_inp" v-model="form.tongzhibianhao" placeholder="通知编号" readonly></el-input>
					</el-form-item>
				</el-col>
				<el-col :span="12">
					<el-form-item label="用户账号" prop="yonghuZhanghao">
						<el-input class="list_inp" v-model="form.yonghuZhanghao" placeholder="用户账号"
							 type="text" :readonly="true" />
					</el-form-item>
				</el-col>

				<el-col :span="12">
					<el-form-item label="用户手机" prop="yonghuShouji">
						<el-input class="list_inp" v-model="form.yonghuShouji" placeholder="用户手机"
							 type="text" :readonly="true" />
					</el-form-item>
				</el-col>

				<el-col :span="12">
					<el-form-item label="通知类型" prop="tongzhiLeixing">
						<el-select class="list_inp" v-model="form.tongzhiLeixing" placeholder="通知类型"
							:readonly="!isAdd||disabledForm.tongzhiLeixing?true:false" style="width:100%;">
							<el-option label="预约成功通知" :value="1"></el-option>
							<el-option label="就诊前提醒" :value="2"></el-option>
							<el-option label="签到提醒" :value="3"></el-option>
						</el-select>
					</el-form-item>
				</el-col>
				<el-col :span="12">
					<el-form-item label="发送方式" prop="fasongFangshi">
						<el-select class="list_inp" v-model="form.fasongFangshi" placeholder="发送方式"
							:readonly="!isAdd||disabledForm.fasongFangshi?true:false" style="width:100%;">
							<el-option label="短信" :value="1"></el-option>
							<el-option label="站内信" :value="2"></el-option>
							<el-option label="短信 + 站内信" :value="3"></el-option>
						</el-select>
					</el-form-item>
				</el-col>
				<el-col :span="12">
					<el-form-item label="发送状态" prop="fasongZhuangtai">
						<el-select class="list_inp" v-model="form.fasongZhuangtai" placeholder="发送状态"
							:readonly="true" style="width:100%;">
							<el-option label="待发送" :value="0"></el-option>
							<el-option label="发送成功" :value="1"></el-option>
							<el-option label="发送失败" :value="2"></el-option>
						</el-select>
					</el-form-item>
				</el-col>
				<el-col :span="12">
					<el-form-item label="接收状态" prop="jieshouZhuangtai">
						<el-select class="list_inp" v-model="form.jieshouZhuangtai" placeholder="接收状态"
							:readonly="true" style="width:100%;">
							<el-option label="未接收" :value="0"></el-option>
							<el-option label="已接收" :value="1"></el-option>
							<el-option label="已读" :value="2"></el-option>
						</el-select>
					</el-form-item>
				</el-col>
				<el-col :span="12">
					<el-form-item label="重试次数" prop="chongshiCishu">
						<el-input class="list_inp" v-model="form.chongshiCishu" placeholder="重试次数"
							 type="text" readonly />
					</el-form-item>
				</el-col>
				<el-col :span="24">
					<el-form-item label="失败原因" prop="shibaiYuanyin">
						<el-input class="list_inp" v-model="form.shibaiYuanyin" placeholder="失败原因"
							 type="text" readonly />
					</el-form-item>
				</el-col>
				<el-col :span="12">
					<el-form-item label="发送时间" prop="fasongShijian">
						<el-date-picker
							class="list_date"
							v-model="form.fasongShijian"
							format="YYYY-MM-DD HH:mm:ss"
							value-format="YYYY-MM-DD HH:mm:ss"
							type="datetime"
							style="width:100%;"
							readonly
							placeholder="发送时间" />
					</el-form-item>
				</el-col>
				<el-col :span="12">
					<el-form-item label="阅读时间" prop="yueduShijian">
						<el-date-picker
							class="list_date"
							v-model="form.yueduShijian"
							format="YYYY-MM-DD HH:mm:ss"
							value-format="YYYY-MM-DD HH:mm:ss"
							type="datetime"
							style="width:100%;"
							readonly
							placeholder="阅读时间" />
					</el-form-item>
				</el-col>
			</el-row>
			<div class="formModel_btn_box">
				<el-button class="formModel_cancel" @click="backClick">取消</el-button>
				<el-button class="formModel_confirm"
                           @click="save"
                           type="success"
				>
					保存
				</el-button>
			</div>
		</el-form>
	</div>
</template>
<script setup>
	import {
		ref,
		getCurrentInstance,
		watch,
		onUnmounted,
		onMounted,
		nextTick,
		computed
	} from 'vue';
	import {
		useRoute,
		useRouter
	} from 'vue-router';
    import moment from "moment";
	const context = getCurrentInstance()?.appContext.config.globalProperties;
	const route = useRoute()
	const router = useRouter()
    //基础信息
	const tableName = 'tongzhifasongjilu'
	const formName = '通知发送记录'
	const breadList = ref([{
		name: formName
	}])
	//获取唯一标识
	const getUUID =()=> {
      return new Date().getTime();
    }
	//form 表单
	const form = ref({
		tongzhibianhao: '',
		yonghuZhanghao: '',
		yonghuShouji: '',
		tongzhiLeixing: 1,
		fasongFangshi: 3,
		fasongZhuangtai: 0,
		jieshouZhuangtai: 0,
		chongshiCishu: 0,
		shibaiYuanyin: '',
		xiaciShishiShijian: '',
		fasongShijian: '',
		yueduShijian: '',
	})
	const formRef = ref(null)
	const id = ref(0)
	const type = ref('')
	const disabledForm = ref({
		tongzhibianhao : true,
		yonghuZhanghao : true,
		yonghuShouji : true,
		tongzhiLeixing : false,
		fasongFangshi : false,
		fasongZhuangtai : true,
		jieshouZhuangtai : true,
		chongshiCishu : true,
		shibaiYuanyin : true,
		xiaciShishiShijian : true,
		fasongShijian : true,
		yueduShijian : true,
	})
	const isAdd = ref(false)
	//表单验证
	const rules = ref({
		tongzhibianhao: [
		],
		yonghuZhanghao: [
		],
		yonghuShouji: [
		],
		tongzhiLeixing: [
		],
		fasongFangshi: [
		],
	})
	//methods

	//methods
	//获取 info
	const getInfo = ()=>{
		context?.$http({
			url: `${tableName}/info/${id.value}`,
			method: 'get'
		}).then(res => {
			let reg=new RegExp('../../../file','g')
			form.value = res.data.data
		})
	}
	const crossRow = ref('')
	const crossTable = ref('')
	const crossTips = ref('')
	const crossColumnName = ref('')
	const crossColumnValue = ref('')
	//初始化
	const init = (formId=null,formType='add',formNames='',row=null,table=null,statusColumnName=null,tips=null,statusColumnValue=null) => {
		if(formId){
			id.value = formId
			type.value = formType
		}
		if(formType == 'add'){
			isAdd.value = true
		}else if(formType == 'info'){
			isAdd.value = false
			getInfo()
		}else if(formType == 'edit'){
			isAdd.value = true
			getInfo()
		}
		else if(formType == 'cross'){
			isAdd.value = true
			for(let x in row){
				if(x=='tongzhibianhao'){
					form.value.tongzhibianhao = row[x];
					disabledForm.value.tongzhibianhao = true;
					continue;
				}
				if(x=='yonghuZhanghao'){
					form.value.yonghuZhanghao = row[x];
					disabledForm.value.yonghuZhanghao = true;
					continue;
				}
				if(x=='yonghuShouji'){
					form.value.yonghuShouji = row[x];
					disabledForm.value.yonghuShouji = true;
					continue;
				}
				if(x=='tongzhiLeixing'){
					form.value.tongzhiLeixing = row[x];
					disabledForm.value.tongzhiLeixing = true;
					continue;
				}
				if(x=='fasongFangshi'){
					form.value.fasongFangshi = row[x];
					disabledForm.value.fasongFangshi = true;
					continue;
				}
				if(x=='fasongZhuangtai'){
					form.value.fasongZhuangtai = row[x];
					disabledForm.value.fasongZhuangtai = true;
					continue;
				}
				if(x=='jieshouZhuangtai'){
					form.value.jieshouZhuangtai = row[x];
					disabledForm.value.jieshouZhuangtai = true;
					continue;
				}
				if(x=='chongshiCishu'){
					form.value.chongshiCishu = row[x];
					disabledForm.value.chongshiCishu = true;
					continue;
				}
				if(x=='shibaiYuanyin'){
					form.value.shibaiYuanyin = row[x];
					disabledForm.value.shibaiYuanyin = true;
					continue;
				}
				if(x=='xiaciShishiShijian'){
					form.value.xiaciShishiShijian = row[x];
					disabledForm.value.xiaciShishiShijian = true;
					continue;
				}
				if(x=='fasongShijian'){
					form.value.fasongShijian = row[x];
					disabledForm.value.fasongShijian = true;
					continue;
				}
				if(x=='yueduShijian'){
					form.value.yueduShijian = row[x];
					disabledForm.value.yueduShijian = true;
					continue;
				}
			}
			if(row){
				crossRow.value = row
			}
			if(table){
				crossTable.value = table
			}
			if(tips){
				crossTips.value = tips
			}
			if(statusColumnName){
				crossColumnName.value = statusColumnName
			}
			if(statusColumnValue){
				crossColumnValue.value = statusColumnValue
			}
		}
		context?.$http({
			url: `${context?.$toolUtil.storageGet('frontSessionTable')}/session`,
			method: 'get'
		}).then(res => {
			var json = res.data.data
            if (localStorage.getItem('autoSave')) {
                localStorage.removeItem('autoSave')
                save()
            }
		})
	}
	//初始化
	//取消
	const backClick = () => {
		history.back()
	}
	//提交
	const save=()=>{
		var table = crossTable.value
		var objcross = JSON.parse(JSON.stringify(crossRow.value))
		let crossUserId = ''
		let crossRefId = ''
		let crossOptNum = ''
		if(type.value == 'cross'){
			if(crossColumnName.value!=''){
				if(!crossColumnName.value.startsWith('[')){
					for(let o in objcross){
						if(o == crossColumnName.value){
							objcross[o] = crossColumnValue.value
						}
					}
					//修改跨表数据
					changeCrossData(objcross)
				}else{
					crossUserId = context?.$toolUtil.storageGet('userid')
					crossRefId = objcross['id']
					crossOptNum = crossColumnName.value.replace(/\[/,"").replace(/\]/,"")
				}
			}
		}
		formRef.value.validate((valid)=>{
			if(valid){
				if(crossUserId&&crossRefId){
					form.value.crossuserid = crossUserId
					form.value.crossrefid = crossRefId
					let params = {
						page: 1,
						limit: 1000, 
						crossuserid:form.value.crossuserid,
						crossrefid:form.value.crossrefid,
					}
					context?.$http({
						url: `${tableName}/page`,
						method: 'get', 
						params: params 
					}).then(res=>{
						if(res.data.data.total>=crossOptNum){
							context?.$toolUtil.message(`${crossTips.value}`,'error')
							return false
						}else{
							context?.$http({
								url: `${tableName}/${!form.value.id ? "save" : "update"}`,
								method: 'post', 
								data: form.value 
							}).then(res=>{
                                context?.$toolUtil.message(`操作成功`,'success')
                                history.back()
							})
						}
					})
				}else{
					context?.$http({
						url: `${tableName}/${!form.value.id ? "save" : "update"}`,
						method: 'post', 
						data: form.value 
					}).then(res=>{
                        context?.$toolUtil.message(`操作成功`,'success')
                        history.back()
					})
				}
			}
		})
	}
	//修改跨表数据
	const changeCrossData=(row)=>{
        if(type.value == 'cross'){
            context?.$http({
                url: `${crossTable.value}/update`,
                method: 'post',
                data: row
            }).then(res=>{})
        }
	}
	onMounted(()=>{
		type.value = route.query.type?route.query.type:'add'
		let row = null
		let table = null
		let statusColumnName = null
		let tips = null
		let statusColumnValue = null
		if(type.value == 'cross'){
			row = context?.$toolUtil.storageGet('crossObj')?JSON.parse(context?.$toolUtil.storageGet('crossObj')):{}
			table = context?.$toolUtil.storageGet('crossTable')
			statusColumnName = context?.$toolUtil.storageGet('crossStatusColumnName')
			tips = context?.$toolUtil.storageGet('crossTips')
			statusColumnValue = context?.$toolUtil.storageGet('crossStatusColumnValue')
		}
		init(route.query.id?route.query.id:null, type.value,'', row, table, statusColumnName, tips, statusColumnValue)
	})
    onUnmounted(()=>{
        Object.keys(localStorage).map(item=>{
            if(item.startsWith('cross')){
                localStorage.removeItem(item)
            }
        })
    })
</script>
<style lang="scss" scoped>
	// 面包屑盒子
	.bread_view {
		:deep(.breadcrumb) {
			.el-breadcrumb__separator {
			}
			.first_breadcrumb {
				.el-breadcrumb__inner {
				}
			}
			.second_breadcrumb {
				.el-breadcrumb__inner {
				}
			}
		}
	}
	// 表单
	.add_form{
		// form item
		:deep(.el-form-item) {
			//label
			.el-form-item__label {
			}
			// 内容盒子
			.el-form-item__content {
				// 输入框
				.list_inp {

				}
				//日期选择器
				.list_date {
				}
			}
		}
	}
	// 按钮盒子
	.formModel_btn_box {
		.formModel_cancel {
		}
		.formModel_cancel:hover {
		}
		
		.formModel_confirm {
		}
		.formModel_confirm:hover {
		}
	}
</style>
<style>
.edit_view {
    width: 1200px;
    margin: 20px auto;
    padding: 20px 20px 20px ;
    background: #fff;
    overflow: hidden;
    border: 0px solid #eee;
    font-size: 16px;
    color:#666;
}
.edit_view .add_form{
    width: 100%;
    padding: 30px;
    border:0px solid #eee
}
.edit_view .add_form .el-form-item{
    margin: 0px 0px 20px;
    display: flex;
}
.edit_view .add_form .el-form-item .el-form-item__label{
    width: 150px;
    background: none;
    text-align: right;
    display: block;
    font-size: 16px;
    color: rgb(51, 51, 51);
    font-weight: 500;
}
.edit_view .add_form .el-form-item .el-form-item__content{
    display: flex;
    justify-content: flex-start;
    align-items: center;
    flex-wrap: wrap;
    width: calc(100% - 120px);
}
.edit_view .add_form .el-form-item .el-form-item__content .list_inp{
    height: 36px;
    line-height: 36px;
    border: 1px solid rgb(221, 221, 221);
    padding: 0px 10px;
    width: 100%;
    box-sizing: border-box;
    background: rgb(255, 255, 255);
    font-size: 16px;
}


.edit_view .add_form .el-form-item .el-form-item__content .list_date{
    line-height: 36px;
    border: 1px solid rgb(221, 221, 221);
    box-sizing: border-box;
    width: 100%;
    border-radius: 0px;
    background: rgb(255, 255, 255);
    font-size: 16px;
}




</style>
