package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.XiezuojiluEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.XiezuojiluVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.XiezuojiluView;


/**
 * 协作记录
 *
 * @author 
 * @email 
 * @date 2025-05-06 12:40:56
 */
public interface XiezuojiluService extends IService<XiezuojiluEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<XiezuojiluVO> selectListVO(Wrapper<XiezuojiluEntity> wrapper);
   	
   	XiezuojiluVO selectVO(@Param("ew") Wrapper<XiezuojiluEntity> wrapper);
   	
   	List<XiezuojiluView> selectListView(Wrapper<XiezuojiluEntity> wrapper);
   	
   	XiezuojiluView selectView(@Param("ew") Wrapper<XiezuojiluEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<XiezuojiluEntity> wrapper);

   	

}

