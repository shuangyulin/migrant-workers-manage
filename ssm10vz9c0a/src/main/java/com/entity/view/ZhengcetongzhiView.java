package com.entity.view;

import com.entity.ZhengcetongzhiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 政策通知
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-05-06 12:40:56
 */
@TableName("zhengcetongzhi")
public class ZhengcetongzhiView  extends ZhengcetongzhiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public ZhengcetongzhiView(){
	}
 
 	public ZhengcetongzhiView(ZhengcetongzhiEntity zhengcetongzhiEntity){
 	try {
			BeanUtils.copyProperties(this, zhengcetongzhiEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
