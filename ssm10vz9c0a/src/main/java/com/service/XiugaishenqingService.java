package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.XiugaishenqingEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.XiugaishenqingVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.XiugaishenqingView;


/**
 * 修改申请
 *
 * @author 
 * @email 
 * @date 2025-05-06 12:40:56
 */
public interface XiugaishenqingService extends IService<XiugaishenqingEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<XiugaishenqingVO> selectListVO(Wrapper<XiugaishenqingEntity> wrapper);
   	
   	XiugaishenqingVO selectVO(@Param("ew") Wrapper<XiugaishenqingEntity> wrapper);
   	
   	List<XiugaishenqingView> selectListView(Wrapper<XiugaishenqingEntity> wrapper);
   	
   	XiugaishenqingView selectView(@Param("ew") Wrapper<XiugaishenqingEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<XiugaishenqingEntity> wrapper);

   	

}

