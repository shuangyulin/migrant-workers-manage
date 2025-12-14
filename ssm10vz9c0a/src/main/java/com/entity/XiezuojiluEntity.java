package com.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.baomidou.mybatisplus.enums.IdType;


/**
 * 协作记录
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2025-05-06 12:40:56
 */
@TableName("xiezuojilu")
public class XiezuojiluEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public XiezuojiluEntity() {
		
	}
	
	public XiezuojiluEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	/**
	 * 主键id
	 */
    @TableId(type = IdType.AUTO)
	private Long id;
	/**
	 * 政策名称
	 */
					
	private String zhengcemingcheng;
	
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
	
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

	public Date getAddtime() {
		return addtime;
	}
	public void setAddtime(Date addtime) {
		this.addtime = addtime;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	/**
	 * 设置：政策名称
	 */
	public void setZhengcemingcheng(String zhengcemingcheng) {
		this.zhengcemingcheng = zhengcemingcheng;
	}
	/**
	 * 获取：政策名称
	 */
	public String getZhengcemingcheng() {
		return zhengcemingcheng;
	}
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
