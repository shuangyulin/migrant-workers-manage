import Vue from 'vue';
//配置路由
import VueRouter from 'vue-router'
Vue.use(VueRouter);
//1.创建组件
import Index from '@/views/index'
import Home from '@/views/home'
import Board from '@/views/board'
import Login from '@/views/login'
import NotFound from '@/views/404'
import UpdatePassword from '@/views/update-password'
import pay from '@/views/pay'
import register from '@/views/register'
import center from '@/views/center'
	import xiugaishenqing from '@/views/modules/xiugaishenqing/list'
	import juzhuzhengshenqing from '@/views/modules/juzhuzhengshenqing/list'
	import zhengcetongzhi from '@/views/modules/zhengcetongzhi/list'
	import xiezuojilu from '@/views/modules/xiezuojilu/list'
	import syslog from '@/views/modules/syslog/list'
	import tousufankui from '@/views/modules/tousufankui/list'
	import shequ from '@/views/modules/shequ/list'
	import jiufendiaojie from '@/views/modules/jiufendiaojie/list'
	import qiyeguanliyuan from '@/views/modules/qiyeguanliyuan/list'
	import tongzhixinxi from '@/views/modules/tongzhixinxi/list'
	import shequgonggao from '@/views/modules/shequgonggao/list'
	import wugongrenyuan from '@/views/modules/wugongrenyuan/list'
	import dianzihetong from '@/views/modules/dianzihetong/list'
	import shequguanliyuan from '@/views/modules/shequguanliyuan/list'
	import hetongfenlei from '@/views/modules/hetongfenlei/list'


//2.配置路由   注意：名字
export const routes = [{
	path: '/',
	name: '系统首页',
	component: Index,
	children: [{
		// 这里不设置值，是把main作为默认页面
		path: '/',
		name: '系统首页',
		component: Home,
		meta: {icon:'', title:'center', affix: true}
	}, {
		path: '/updatePassword',
		name: '修改密码',
		component: UpdatePassword,
		meta: {icon:'', title:'updatePassword'}
	}, {
		path: '/pay',
		name: '支付',
		component: pay,
		meta: {icon:'', title:'pay'}
	}, {
		path: '/center',
		name: '个人信息',
		component: center,
		meta: {icon:'', title:'center'}
	}
	,{
		path: '/xiugaishenqing',
		name: '修改申请',
		component: xiugaishenqing
	}
	,{
		path: '/juzhuzhengshenqing',
		name: '居住证申请',
		component: juzhuzhengshenqing
	}
	,{
		path: '/zhengcetongzhi',
		name: '政策通知',
		component: zhengcetongzhi
	}
	,{
		path: '/xiezuojilu',
		name: '协作记录',
		component: xiezuojilu
	}
	,{
		path: '/syslog',
		name: '系统日志',
		component: syslog
	}
	,{
		path: '/tousufankui',
		name: '投诉反馈',
		component: tousufankui
	}
	,{
		path: '/shequ',
		name: '社区',
		component: shequ
	}
	,{
		path: '/jiufendiaojie',
		name: '纠纷调解',
		component: jiufendiaojie
	}
	,{
		path: '/qiyeguanliyuan',
		name: '企业管理员',
		component: qiyeguanliyuan
	}
	,{
		path: '/tongzhixinxi',
		name: '通知信息',
		component: tongzhixinxi
	}
	,{
		path: '/shequgonggao',
		name: '社区公告',
		component: shequgonggao
	}
	,{
		path: '/wugongrenyuan',
		name: '务工人员',
		component: wugongrenyuan
	}
	,{
		path: '/dianzihetong',
		name: '电子合同',
		component: dianzihetong
	}
	,{
		path: '/shequguanliyuan',
		name: '社区管理员',
		component: shequguanliyuan
	}
	,{
		path: '/hetongfenlei',
		name: '合同分类',
		component: hetongfenlei
	}
	]
	},
	{
		path: '/login',
		name: 'login',
		component: Login,
		meta: {icon:'', title:'login'}
	},
	{
		path: '/board',
		name: 'board',
		component: Board,
		meta: {icon:'', title:'board'}
	},
	{
		path: '/register',
		name: 'register',
		component: register,
		meta: {icon:'', title:'register'}
	},
	{
		path: '*',
		component: NotFound
	}
]
//3.实例化VueRouter  注意：名字
const router = new VueRouter({
	mode: 'hash',
	/*hash模式改为history*/
	routes // （缩写）相当于 routes: routes
})
const originalPush = VueRouter.prototype.push
//修改原型对象中的push方法
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}
export default router;
