package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.WugongrenyuanEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.WugongrenyuanVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.WugongrenyuanView;


/**
 * 务工人员
 *
 * @author 
 * @email 
 * @date 2025-05-06 12:40:55
 */
public interface WugongrenyuanService extends IService<WugongrenyuanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<WugongrenyuanVO> selectListVO(Wrapper<WugongrenyuanEntity> wrapper);
   	
   	WugongrenyuanVO selectVO(@Param("ew") Wrapper<WugongrenyuanEntity> wrapper);
   	
   	List<WugongrenyuanView> selectListView(Wrapper<WugongrenyuanEntity> wrapper);
   	
   	WugongrenyuanView selectView(@Param("ew") Wrapper<WugongrenyuanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<WugongrenyuanEntity> wrapper);

   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<WugongrenyuanEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<WugongrenyuanEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<WugongrenyuanEntity> wrapper);

    List<Map<String, Object>> nianlingSectionStat(Map<String, Object> params,Wrapper<WugongrenyuanEntity> wrapper);


}

