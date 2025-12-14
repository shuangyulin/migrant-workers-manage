package com.entity.view;

import com.entity.QiyeguanliyuanEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 企业管理员
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-05-06 12:40:55
 */
@TableName("qiyeguanliyuan")
public class QiyeguanliyuanView  extends QiyeguanliyuanEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public QiyeguanliyuanView(){
	}
 
 	public QiyeguanliyuanView(QiyeguanliyuanEntity qiyeguanliyuanEntity){
 	try {
			BeanUtils.copyProperties(this, qiyeguanliyuanEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
