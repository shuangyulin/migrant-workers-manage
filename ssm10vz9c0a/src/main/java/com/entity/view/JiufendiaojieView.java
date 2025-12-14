package com.entity.view;

import com.entity.JiufendiaojieEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 纠纷调解
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-05-06 12:40:56
 */
@TableName("jiufendiaojie")
public class JiufendiaojieView  extends JiufendiaojieEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public JiufendiaojieView(){
	}
 
 	public JiufendiaojieView(JiufendiaojieEntity jiufendiaojieEntity){
 	try {
			BeanUtils.copyProperties(this, jiufendiaojieEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
