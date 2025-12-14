package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.DianzihetongEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.DianzihetongVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.DianzihetongView;


/**
 * 电子合同
 *
 * @author 
 * @email 
 * @date 2025-05-06 12:40:56
 */
public interface DianzihetongService extends IService<DianzihetongEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DianzihetongVO> selectListVO(Wrapper<DianzihetongEntity> wrapper);
   	
   	DianzihetongVO selectVO(@Param("ew") Wrapper<DianzihetongEntity> wrapper);
   	
   	List<DianzihetongView> selectListView(Wrapper<DianzihetongEntity> wrapper);
   	
   	DianzihetongView selectView(@Param("ew") Wrapper<DianzihetongEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DianzihetongEntity> wrapper);

   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<DianzihetongEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<DianzihetongEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<DianzihetongEntity> wrapper);



}

