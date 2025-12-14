package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.JuzhuzhengshenqingEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.JuzhuzhengshenqingVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.JuzhuzhengshenqingView;


/**
 * 居住证申请
 *
 * @author 
 * @email 
 * @date 2025-05-06 12:40:56
 */
public interface JuzhuzhengshenqingService extends IService<JuzhuzhengshenqingEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<JuzhuzhengshenqingVO> selectListVO(Wrapper<JuzhuzhengshenqingEntity> wrapper);
   	
   	JuzhuzhengshenqingVO selectVO(@Param("ew") Wrapper<JuzhuzhengshenqingEntity> wrapper);
   	
   	List<JuzhuzhengshenqingView> selectListView(Wrapper<JuzhuzhengshenqingEntity> wrapper);
   	
   	JuzhuzhengshenqingView selectView(@Param("ew") Wrapper<JuzhuzhengshenqingEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<JuzhuzhengshenqingEntity> wrapper);

   	

}

