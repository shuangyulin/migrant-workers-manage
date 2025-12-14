package com.entity.view;

import com.entity.XiezuojiluEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 协作记录
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-05-06 12:40:56
 */
@TableName("xiezuojilu")
public class XiezuojiluView  extends XiezuojiluEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public XiezuojiluView(){
	}
 
 	public XiezuojiluView(XiezuojiluEntity xiezuojiluEntity){
 	try {
			BeanUtils.copyProperties(this, xiezuojiluEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
