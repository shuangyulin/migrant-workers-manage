<template>
	<div class="addEdit-block">
		<el-form
			class="add-update-preview"
			ref="ruleForm"
			:model="ruleForm"
			:rules="rules"
			label-width="180px"
		>
			<template >
				<el-form-item class="input" v-if="type!='info'"  label="合同编号" prop="hetongbianhao" >
					<el-input v-model="ruleForm.hetongbianhao" placeholder="合同编号" clearable  :readonly="ro.hetongbianhao"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="合同编号" prop="hetongbianhao" >
					<el-input v-model="ruleForm.hetongbianhao" placeholder="合同编号" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="合同名称" prop="hetongmingcheng" >
					<el-input v-model="ruleForm.hetongmingcheng" placeholder="合同名称" clearable  :readonly="ro.hetongmingcheng"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="合同名称" prop="hetongmingcheng" >
					<el-input v-model="ruleForm.hetongmingcheng" placeholder="合同名称" readonly></el-input>
				</el-form-item>
				<el-form-item class="select" v-if="type!='info'"  label="合同分类" prop="hetongfenlei" >
					<el-select :disabled="ro.hetongfenlei" v-model="ruleForm.hetongfenlei" placeholder="请选择合同分类" >
						<el-option
							v-for="(item,index) in hetongfenleiOptions"
							v-bind:key="index"
							:label="item"
							:value="item">
						</el-option>
					</el-select>
				</el-form-item>
				<el-form-item v-else class="input" label="合同分类" prop="hetongfenlei" >
					<el-input v-model="ruleForm.hetongfenlei"
						placeholder="合同分类" readonly></el-input>
				</el-form-item>
				<el-form-item class="upload" v-if="type!='info'&& !ro.hetongfujian" label="合同附件" prop="hetongfujian" >
					<file-upload
						tip="点击上传合同附件"
						action="file/upload"
						:limit="1"
						:type="3"
						:multiple="true"
						:fileUrls="ruleForm.hetongfujian?ruleForm.hetongfujian:''"
						@change="hetongfujianUploadChange"
					></file-upload>
				</el-form-item>  
				<el-form-item v-else-if="ruleForm.hetongfujian" label="合同附件" prop="hetongfujian" >
					<el-button class="downBtn" type="text" size="small" @click="download($base.url+ruleForm.hetongfujian)">
						<span class="icon iconfont icon-xiazai6"></span>
						下载
					</el-button>
				</el-form-item>
				<el-form-item v-else-if="!ruleForm.hetongfujian" label="合同附件" prop="hetongfujian" >
					<el-button class="unBtn" type="text" size="small">
						<span class="icon iconfont icon-xihuan"></span>
						暂无
					</el-button>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="账号" prop="zhanghao" >
					<el-input v-model="ruleForm.zhanghao" placeholder="账号" clearable  :readonly="ro.zhanghao"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="账号" prop="zhanghao" >
					<el-input v-model="ruleForm.zhanghao" placeholder="账号" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="姓名" prop="xingming" >
					<el-input v-model="ruleForm.xingming" placeholder="姓名" clearable  :readonly="ro.xingming"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="姓名" prop="xingming" >
					<el-input v-model="ruleForm.xingming" placeholder="姓名" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="手机号码" prop="shoujihaoma" >
					<el-input v-model="ruleForm.shoujihaoma" placeholder="手机号码" clearable  :readonly="ro.shoujihaoma"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="手机号码" prop="shoujihaoma" >
					<el-input v-model="ruleForm.shoujihaoma" placeholder="手机号码" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="企业账号" prop="qiyezhanghao" >
					<el-input v-model="ruleForm.qiyezhanghao" placeholder="企业账号" clearable  :readonly="ro.qiyezhanghao"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="企业账号" prop="qiyezhanghao" >
					<el-input v-model="ruleForm.qiyezhanghao" placeholder="企业账号" readonly></el-input>
				</el-form-item>
				<el-form-item class="date" v-if="type!='info'" label="有效期至" prop="youxiaoqizhi" >
					<el-date-picker
						format="yyyy 年 MM 月 dd 日"
						value-format="yyyy-MM-dd"
						v-model="ruleForm.youxiaoqizhi" 
						type="date"
						:readonly="ro.youxiaoqizhi"
						:picker-options="youxiaoqizhiPickerOptions"
						placeholder="有效期至"
					></el-date-picker> 
				</el-form-item>
				<el-form-item class="input" v-else-if="ruleForm.youxiaoqizhi" label="有效期至" prop="youxiaoqizhi" >
					<el-input v-model="ruleForm.youxiaoqizhi" placeholder="有效期至" readonly></el-input>
				</el-form-item>
				<el-form-item class="date" v-if="type!='info'" label="上传时间" prop="shangchuanshijian" >
					<el-date-picker
						format="yyyy 年 MM 月 dd 日"
						value-format="yyyy-MM-dd"
						v-model="ruleForm.shangchuanshijian" 
						type="date"
						:readonly="ro.shangchuanshijian"
						placeholder="上传时间"
					></el-date-picker> 
				</el-form-item>
				<el-form-item class="input" v-else-if="ruleForm.shangchuanshijian" label="上传时间" prop="shangchuanshijian" >
					<el-input v-model="ruleForm.shangchuanshijian" placeholder="上传时间" readonly></el-input>
				</el-form-item>
			</template>
			<el-form-item class="textarea" v-if="type!='info'" label="合同内容" prop="hetongneirong" >
				<el-input
					style="min-width: 200px; max-width: 600px;"
					type="textarea"
					:rows="8"
					placeholder="合同内容"
					v-model="ruleForm.hetongneirong" >
				</el-input>
			</el-form-item>
			<el-form-item v-else-if="ruleForm.hetongneirong" label="合同内容" prop="hetongneirong" >
				<span class="text">{{ruleForm.hetongneirong}}</span>
			</el-form-item>
			<el-form-item class="btn">
				<el-button class="btn3"  v-if="type!='info'" type="success" @click="onSubmit">
					<span class="icon iconfont icon-xihuan"></span>
					提交
				</el-button>
				<el-button class="btn4" v-if="type!='info'" type="success" @click="back()">
					<span class="icon iconfont icon-xihuan"></span>
					取消
				</el-button>
				<el-button class="btn5" v-if="type=='info'" type="success" @click="back()">
					<span class="icon iconfont icon-xihuan"></span>
					返回
				</el-button>
			</el-form-item>
		</el-form>
    

	</div>
</template>
<script>
	export default {
		data() {
			return {
				id: '',
				type: '',
			
			
				ro:{
					hetongbianhao : false,
					hetongmingcheng : false,
					hetongfenlei : false,
					hetongfujian : false,
					zhanghao : false,
					xingming : false,
					shoujihaoma : false,
					qiyezhanghao : false,
					youxiaoqizhi : false,
					shangchuanshijian : false,
					hetongneirong : false,
				},
			
				ruleForm: {
					hetongbianhao: '',
					hetongmingcheng: '',
					hetongfenlei: '',
					hetongfujian: '',
					zhanghao: '',
					xingming: '',
					shoujihaoma: '',
					qiyezhanghao: '',
					youxiaoqizhi: '',
					shangchuanshijian: '',
					hetongneirong: '',
				},
				hetongfenleiOptions: [],

				youxiaoqizhiPickerOptions: {
					disabledDate(time) {
						return time.getTime() < Date.now() - 8.64e7;
					}
				},
				rules: {
					hetongbianhao: [
						{ required: true, message: '合同编号不能为空', trigger: 'blur' },
					],
					hetongmingcheng: [
						{ required: true, message: '合同名称不能为空', trigger: 'blur' },
					],
					hetongfenlei: [
						{ required: true, message: '合同分类不能为空', trigger: 'blur' },
					],
					hetongfujian: [
					],
					zhanghao: [
					],
					xingming: [
					],
					shoujihaoma: [
					],
					qiyezhanghao: [
					],
					youxiaoqizhi: [
					],
					shangchuanshijian: [
					],
					hetongneirong: [
					],
				},
			};
		},
		props: ["parent"],
		computed: {



		},
		components: {
		},
		created() {
			this.ruleForm.shangchuanshijian = this.getCurDate()
		},
		methods: {
			// 下载
			download(file){
				window.open(`${file}`)
			},
			// 初始化
			init(id,type) {
				if (id) {
					this.id = id;
					this.type = type;
				}
				if(this.type=='info'||this.type=='else'||this.type=='msg'){
					this.info(id);
				}else if(this.type=='logistics'){
					for(let x in this.ro) {
						this.ro[x] = true
					}
					this.logistics=false;
					this.info(id);
				}else if(this.type=='cross'){
					var obj = this.$storage.getObj('crossObj');
					for (var o in obj){
						if(o=='hetongbianhao'){
							this.ruleForm.hetongbianhao = obj[o];
							this.ro.hetongbianhao = true;
							continue;
						}
						if(o=='hetongmingcheng'){
							this.ruleForm.hetongmingcheng = obj[o];
							this.ro.hetongmingcheng = true;
							continue;
						}
						if(o=='hetongfenlei'){
							this.ruleForm.hetongfenlei = obj[o];
							this.ro.hetongfenlei = true;
							continue;
						}
						if(o=='hetongfujian'){
							this.ruleForm.hetongfujian = obj[o];
							this.ro.hetongfujian = true;
							continue;
						}
						if(o=='zhanghao'){
							this.ruleForm.zhanghao = obj[o];
							this.ro.zhanghao = true;
							continue;
						}
						if(o=='xingming'){
							this.ruleForm.xingming = obj[o];
							this.ro.xingming = true;
							continue;
						}
						if(o=='shoujihaoma'){
							this.ruleForm.shoujihaoma = obj[o];
							this.ro.shoujihaoma = true;
							continue;
						}
						if(o=='qiyezhanghao'){
							this.ruleForm.qiyezhanghao = obj[o];
							this.ro.qiyezhanghao = true;
							continue;
						}
						if(o=='youxiaoqizhi'){
							this.ruleForm.youxiaoqizhi = obj[o];
							this.ro.youxiaoqizhi = true;
							continue;
						}
						if(o=='shangchuanshijian'){
							this.ruleForm.shangchuanshijian = obj[o];
							this.ro.shangchuanshijian = true;
							continue;
						}
						if(o=='hetongneirong'){
							this.ruleForm.hetongneirong = obj[o];
							this.ro.hetongneirong = true;
							continue;
						}
					}
				}
				// 获取用户信息
				this.$http({
					url: `${this.$storage.get('sessionTable')}/session`,
					method: "get"
				}).then(({ data }) => {
					if (data && data.code === 0) {
						var json = data.data;
						if(((json.zhanghao!=''&&json.zhanghao) || json.zhanghao==0) && this.$storage.get("role")!="管理员"){
							this.ruleForm.zhanghao = json.zhanghao
							this.ro.zhanghao = true;
						}
						if(((json.xingming!=''&&json.xingming) || json.xingming==0) && this.$storage.get("role")!="管理员"){
							this.ruleForm.xingming = json.xingming
							this.ro.xingming = true;
						}
						if(((json.shoujihaoma!=''&&json.shoujihaoma) || json.shoujihaoma==0) && this.$storage.get("role")!="管理员"){
							this.ruleForm.shoujihaoma = json.shoujihaoma
							this.ro.shoujihaoma = true;
						}
						if(((json.qiyezhanghao!=''&&json.qiyezhanghao) || json.qiyezhanghao==0) && this.$storage.get("role")!="管理员"){
							this.ruleForm.qiyezhanghao = json.qiyezhanghao
							this.ro.qiyezhanghao = true;
						}
					} else {
						this.$message.error(data.msg);
					}
				});
				this.$http({
					url: `option/hetongfenlei/hetongfenlei`,
					method: "get"
				}).then(({ data }) => {
					if (data && data.code === 0) {
						this.hetongfenleiOptions = data.data;
					} else {
						this.$message.error(data.msg);
					}
				});
			
			},
			// 多级联动参数

			info(id) {
				this.$http({
					url: `dianzihetong/info/${id}`,
					method: "get"
				}).then(({ data }) => {
					if (data && data.code === 0) {
						this.ruleForm = data.data;
						//解决前台上传图片后台不显示的问题
						let reg=new RegExp('../../../upload','g')//g代表全部
					} else {
						this.$message.error(data.msg);
					}
				});
			},

			// 提交
			async onSubmit() {
					if(this.ruleForm.hetongfujian!=null) {
						this.ruleForm.hetongfujian = this.ruleForm.hetongfujian.replace(new RegExp(this.$base.url,"g"),"");
					}
					var objcross = this.$storage.getObj('crossObj');
					if(!this.ruleForm.id) {
						delete this.ruleForm.userid
					}
					await this.$refs["ruleForm"].validate(async valid => {
						if (valid) {
							if(this.type=='cross'){
								var statusColumnName = this.$storage.get('statusColumnName');
								var statusColumnValue = this.$storage.get('statusColumnValue');
								if(statusColumnName!='') {
									var obj = this.$storage.getObj('crossObj');
									if(statusColumnName && !statusColumnName.startsWith("[")) {
										for (var o in obj){
											if(o==statusColumnName){
												obj[o] = statusColumnValue;
											}
										}
										var table = this.$storage.get('crossTable');
										await this.$http({
											url: `${table}/update`,
											method: "post",
											data: obj
										}).then(({ data }) => {});
									}
								}
							}
							
							await this.$http({
								url: `dianzihetong/${!this.ruleForm.id ? "save" : "update"}`,
								method: "post",
								data: this.ruleForm
							}).then(async ({ data }) => {
								if (data && data.code === 0) {
									this.$message({
										message: "操作成功",
										type: "success",
										duration: 1500,
										onClose: () => {
											this.parent.showFlag = true;
											this.parent.addOrUpdateFlag = false;
											this.parent.dianzihetongCrossAddOrUpdateFlag = false;
											this.parent.search();
											this.parent.contentStyleChange();
										}
									});
								} else {
									this.$message.error(data.msg);
								}
							});
						}
					});
			},
			// 获取uuid
			getUUID () {
				return new Date().getTime();
			},
			// 返回
			back() {
				this.parent.showFlag = true;
				this.parent.addOrUpdateFlag = false;
				this.parent.dianzihetongCrossAddOrUpdateFlag = false;
				this.parent.contentStyleChange();
			},
			hetongfujianUploadChange(fileUrls) {
				this.ruleForm.hetongfujian = fileUrls;
			},
		}
	};
</script>
<style lang="scss" scoped>
	.addEdit-block {
		padding: 50px 20px 20px;
		background: none;
	}
	.add-update-preview {
		border: 1px solid #BFBFBF;
		padding: 42px  25% 42px  15%;
		margin: 0 auto;
		background: #fff;
		display: flex;
		flex-wrap: wrap;
	}
	.amap-wrapper {
		width: 100%;
		height: 500px;
	}
	
	.search-box {
		position: absolute;
	}
	
	.el-date-editor.el-input {
		width: auto;
	}
	.add-update-preview /deep/ .el-form-item {
		border: 0px solid #eee;
		padding: 0;
		margin: 0 0 20px!important;
		width: 100%;
	}
	.add-update-preview .el-form-item /deep/ .el-form-item__label {
		border: 0px solid #B1DBE0;
		padding: 0 10px 0 0;
		margin: 0;
		color: #02A79C;
		background: none;
		font-weight: 400;
		width: 180px;
		font-size: 16px;
		line-height: 40px;
		text-align: right;
		height: auto;
	}
	
	.add-update-preview .el-form-item /deep/ .el-form-item__content {
		margin-left: 180px;
	}
	.add-update-preview .el-form-item span.text {
		border: 1px solid #85B3B9;
		cursor: pointer;
		padding: 10px;
		margin: 0 0px 0 0;
		color: #85B3B9;
		font-weight: 400;
		display: block;
		font-size: 14px;
		line-height: 24px;
		border-radius: 0px;
		background: #fff;
		width: 100%;
		text-align: left;
		height: auto;
	}
	
	.add-update-preview .el-input {
		width: 100%;
	}
	.add-update-preview .el-input /deep/ .el-input__inner {
		border-radius: 0px;
		padding: 0 12px;
		margin: 0;
		color: #85B3B9;
		width: auto;
		font-size: 14px;
		border-color: #B1DBE0;
		border-width: 1px;
		border-style: solid ;
		min-width: 100%;
		height: 40px;
	}
	.add-update-preview .el-input /deep/ .el-input__inner[readonly="readonly"] {
		border-radius: 0px;
		padding: 0 12px;
		margin: 0;
		color: #85B3B9;
		width: auto;
		font-size: 14px;
		border-color: #B1DBE0;
		border-width: 1px;
		border-style: solid ;
		min-width: 100%;
		height: 40px;
	}
	.add-update-preview .el-input-number {
		text-align: left;
		width: 100%;
	}
	.add-update-preview .el-input-number /deep/ .el-input__inner {
		text-align: left;
		border-radius: 0px;
		padding: 0 12px;
		margin: 0;
		color: #85B3B9;
		width: auto;
		font-size: 14px;
		border-color: #B1DBE0;
		border-width: 1px;
		border-style: solid ;
		min-width: 100%;
		height: 40px;
	}
	.add-update-preview .el-input-number /deep/ .is-disabled .el-input__inner {
		text-align: left;
		border-radius: 0px;
		padding: 0 12px;
		margin: 0;
		color: #85B3B9;
		width: auto;
		font-size: 14px;
		border-color: #B1DBE0;
		border-width: 1px;
		border-style: solid ;
		min-width: 100%;
		height: 40px;
	}
	.add-update-preview .el-input-number /deep/ .el-input-number__decrease {
		display: none;
	}
	.add-update-preview .el-input-number /deep/ .el-input-number__increase {
		display: none;
	}
	.add-update-preview .el-select {
		width: 100%;
	}
	.add-update-preview .el-select /deep/ .el-input__inner {
		border-radius: 0px;
		padding: 0 12px;
		margin: 0;
		color: #85B3B9;
		width: auto;
		font-size: 14px;
		border-color: #B1DBE0;
		border-width: 1px;
		border-style: solid ;
		min-width: 100%;
		height: 40px;
	}
	.add-update-preview .el-select /deep/ .is-disabled .el-input__inner {
		border-radius: 0px;
		padding: 0 12px;
		margin: 0;
		color: #85B3B9;
		width: auto;
		font-size: 14px;
		border-color: #B1DBE0;
		border-width: 1px;
		border-style: solid ;
		min-width: 100%;
		height: 40px;
	}
	.add-update-preview .el-date-editor {
		width: 100%;
	}
	.add-update-preview .el-date-editor /deep/ .el-input__inner {
		border-radius: 0px;
		padding: 0 30px;
		color: #85B3B9;
		width: auto;
		font-size: 14px;
		border-color: #B1DBE0;
		border-width: 1px;
		border-style: solid ;
		min-width: 100%;
		height: 40px;
	}
	.add-update-preview .el-date-editor /deep/ .el-input__inner[readonly="readonly"] {
		border-radius: 0px;
		padding: 0 30px;
		color: #85B3B9;
		width: auto;
		font-size: 14px;
		border-color: #B1DBE0;
		border-width: 1px;
		border-style: solid ;
		min-width: 100%;
		height: 40px;
	}
	.add-update-preview .viewBtn {
		border: 1px solid #85B3B9;
		cursor: pointer;
		padding: 0 15px;
		margin: 0 20px 0 0;
		color: #85B3B9;
		font-weight: 400;
		font-size: 14px;
		line-height: 40px;
		border-radius: 0px;
		background: #fff;
		width: 100%;
		text-align: left;
		height: 40px;
		.iconfont {
			margin: 0 2px;
			color: #85B3B9;
			font-size: 14px;
			height: 70px;
		}
	}
	.add-update-preview .viewBtn:hover {
		opacity: 0.8;
	}
	.add-update-preview .downBtn {
		border: 1px solid #85B3B9;
		cursor: pointer;
		padding: 0 15px;
		margin: 0 20px 0 0;
		color: #85B3B9;
		font-weight: 400;
		font-size: 14px;
		line-height: 40px;
		border-radius: 0px;
		background: #fff;
		width: 100%;
		text-align: left;
		height: 40px;
		.iconfont {
			margin: 0 2px;
			color: #85B3B9;
			font-size: 14px;
			height: 70px;
		}
	}
	.add-update-preview .downBtn:hover {
		opacity: 0.8;
	}
	.add-update-preview .unBtn {
		border: 1px solid #85B3B9;
		cursor: pointer;
		padding: 0 15px;
		margin: 0 20px 0 0;
		color: #85B3B9;
		font-weight: 400;
		font-size: 14px;
		line-height: 44px;
		border-radius: 0px;
		background: #fff;
		width: 100%;
		text-align: left;
		height: 44px;
		.iconfont {
			margin: 0 2px;
			color: #fff;
			display: none;
			font-size: 14px;
			height: 34px;
		}
	}
	.add-update-preview .unBtn:hover {
		opacity: 0.8;
	}
	.add-update-preview /deep/ .el-upload--picture-card {
		background: transparent;
		border: 0;
		border-radius: 0;
		width: auto;
		height: auto;
		line-height: initial;
		vertical-align: middle;
	}
	
	.add-update-preview /deep/ .upload .upload-img {
		border-radius: 0px;
		padding: 0 12px;
		color: #85B3B9;
		font-weight: 500;
		object-fit: cover;
		width: 100px;
		font-size: 32px;
		border-color: #B1DBE0;
		border-width: 1px;
		line-height: 70px;
		border-style: solid ;
		height: 70px;
	}
	
	.add-update-preview /deep/ .el-upload-list .el-upload-list__item {
		border-radius: 0px;
		padding: 0 12px;
		color: #85B3B9;
		font-weight: 500;
		object-fit: cover;
		width: 100px;
		font-size: 32px;
		border-color: #B1DBE0;
		border-width: 1px;
		line-height: 70px;
		border-style: solid ;
		height: 70px;
	}
	
	.add-update-preview /deep/ .el-upload .el-icon-plus {
		border-radius: 0px;
		padding: 0 12px;
		color: #85B3B9;
		font-weight: 500;
		object-fit: cover;
		width: 100px;
		font-size: 32px;
		border-color: #B1DBE0;
		border-width: 1px;
		line-height: 70px;
		border-style: solid ;
		height: 70px;
	}
	.add-update-preview /deep/ .el-upload__tip {
		color: #666;
		white-space: nowrap;
		font-size: 14px;
		min-width: 100px;
	}
	
	.add-update-preview .el-textarea /deep/ .el-textarea__inner {
		border: 1px solid #B1DBE0;
		border-radius: 0px;
		padding: 12px;
		color: #85B3B9;
		background: #fff;
		width: 100%;
		font-size: 14px;
		min-height: 150px;
		height: auto;
	}
	.add-update-preview .el-textarea /deep/ .el-textarea__inner[readonly="readonly"] {
				border: 1px solid #B1DBE0;
				border-radius: 0px;
				padding: 12px;
				color: #85B3B9;
				background: #fff;
				width: 100%;
				font-size: 14px;
				height: auto;
			}
	.add-update-preview .el-form-item.btn {
		padding: 0;
		margin: 30px 0;
		width: 100%;
		.btn1 {
			border: 0px solid #ccc;
			cursor: pointer;
			border-radius: 5px;
			padding: 0 10px;
			margin: 0 10px 0 0;
			color: #fff;
			background: #02A79C;
			width: auto;
			font-size: 16px;
			min-width: 110px;
			height: 40px;
			.iconfont {
				margin: 0 2px;
				color: #fff;
				display: none;
				font-size: 14px;
				height: 40px;
			}
		}
		.btn1:hover {
			opacity: 0.8;
		}
		.btn2 {
			border: 2px solid #02A79C;
			cursor: pointer;
			border-radius: 4px;
			padding: 0 10px;
			margin: 0 10px 0 0;
			color: #02A79C;
			background: none;
			width: auto;
			font-size: 16px;
			min-width: 110px;
			height: 40px;
			.iconfont {
				margin: 0 2px;
				color: #fff;
				display: none;
				font-size: 14px;
				height: 34px;
			}
		}
		.btn2:hover {
			opacity: 0.8;
		}
		.btn3 {
			border: 2px solid #02A79C;
			cursor: pointer;
			border-radius: 4px;
			padding: 0 10px;
			margin: 0 10px 0 0;
			color: #02A79C;
			background: none;
			width: auto;
			font-size: 16px;
			min-width: 110px;
			height: 40px;
			.iconfont {
				margin: 0 2px;
				color: #fff;
				display: none;
				font-size: 14px;
				height: 40px;
			}
		}
		.btn3:hover {
			opacity: 0.8;
		}
		.btn4 {
			border: 2px solid #02A79C;
			cursor: pointer;
			border-radius: 4px;
			padding: 0 10px;
			margin: 0 10px 0 0;
			color: #02A79C;
			background: none;
			width: auto;
			font-size: 16px;
			min-width: 110px;
			height: 40px;
			.iconfont {
				margin: 0 2px;
				color: #fff;
				display: none;
				font-size: 14px;
				height: 40px;
			}
		}
		.btn4:hover {
			opacity: 0.8;
		}
		.btn5 {
			border: 2px solid #02A79C;
			cursor: pointer;
			border-radius: 4px;
			padding: 0 10px;
			margin: 0 10px 0 0;
			color: #02A79C;
			background: none;
			width: auto;
			font-size: 16px;
			min-width: 110px;
			height: 40px;
			.iconfont {
				margin: 0 2px;
				color: #fff;
				display: none;
				font-size: 14px;
				height: 40px;
			}
		}
		.btn5:hover {
			opacity: 0.8;
		}
	}
</style>
