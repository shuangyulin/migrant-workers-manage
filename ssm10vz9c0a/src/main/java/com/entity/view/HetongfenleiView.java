package com.entity.view;

import com.entity.HetongfenleiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 合同分类
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-05-06 12:40:55
 */
@TableName("hetongfenlei")
public class HetongfenleiView  extends HetongfenleiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public HetongfenleiView(){
	}
 
 	public HetongfenleiView(HetongfenleiEntity hetongfenleiEntity){
 	try {
			BeanUtils.copyProperties(this, hetongfenleiEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
