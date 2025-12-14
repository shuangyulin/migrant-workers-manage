package com.entity.model;

import com.entity.XiezuojiluEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;
import java.io.Serializable;
 

/**
 * 协作记录
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2025-05-06 12:40:56
 */
public class XiezuojiluModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 企业账号
	 */
	
	private String qiyezhanghao;
		
	/**
	 * 企业名称
	 */
	
	private String qiyemingcheng;
		
	/**
	 * 联系方式
	 */
	
	private String lianxifangshi;
		
	/**
	 * 执行时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date zhixingshijian;
		
	/**
	 * 反馈报告
	 */
	
	private String fankuibaogao;
		
	/**
	 * 执行内容
	 */
	
	private String zhixingneirong;
				
	
	/**
	 * 设置：企业账号
	 */
	 
	public void setQiyezhanghao(String qiyezhanghao) {
		this.qiyezhanghao = qiyezhanghao;
	}
	
	/**
	 * 获取：企业账号
	 */
	public String getQiyezhanghao() {
		return qiyezhanghao;
	}
				
	
	/**
	 * 设置：企业名称
	 */
	 
	public void setQiyemingcheng(String qiyemingcheng) {
		this.qiyemingcheng = qiyemingcheng;
	}
	
	/**
	 * 获取：企业名称
	 */
	public String getQiyemingcheng() {
		return qiyemingcheng;
	}
				
	
	/**
	 * 设置：联系方式
	 */
	 
	public void setLianxifangshi(String lianxifangshi) {
		this.lianxifangshi = lianxifangshi;
	}
	
	/**
	 * 获取：联系方式
	 */
	public String getLianxifangshi() {
		return lianxifangshi;
	}
				
	
	/**
	 * 设置：执行时间
	 */
	 
	public void setZhixingshijian(Date zhixingshijian) {
		this.zhixingshijian = zhixingshijian;
	}
	
	/**
	 * 获取：执行时间
	 */
	public Date getZhixingshijian() {
		return zhixingshijian;
	}
				
	
	/**
	 * 设置：反馈报告
	 */
	 
	public void setFankuibaogao(String fankuibaogao) {
		this.fankuibaogao = fankuibaogao;
	}
	
	/**
	 * 获取：反馈报告
	 */
	public String getFankuibaogao() {
		return fankuibaogao;
	}
				
	
	/**
	 * 设置：执行内容
	 */
	 
	public void setZhixingneirong(String zhixingneirong) {
		this.zhixingneirong = zhixingneirong;
	}
	
	/**
	 * 获取：执行内容
	 */
	public String getZhixingneirong() {
		return zhixingneirong;
	}
			
}
