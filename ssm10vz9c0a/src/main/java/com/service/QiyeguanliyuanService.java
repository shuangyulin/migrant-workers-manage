package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.QiyeguanliyuanEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.QiyeguanliyuanVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.QiyeguanliyuanView;


/**
 * 企业管理员
 *
 * @author 
 * @email 
 * @date 2025-05-06 12:40:55
 */
public interface QiyeguanliyuanService extends IService<QiyeguanliyuanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<QiyeguanliyuanVO> selectListVO(Wrapper<QiyeguanliyuanEntity> wrapper);
   	
   	QiyeguanliyuanVO selectVO(@Param("ew") Wrapper<QiyeguanliyuanEntity> wrapper);
   	
   	List<QiyeguanliyuanView> selectListView(Wrapper<QiyeguanliyuanEntity> wrapper);
   	
   	QiyeguanliyuanView selectView(@Param("ew") Wrapper<QiyeguanliyuanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<QiyeguanliyuanEntity> wrapper);

   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<QiyeguanliyuanEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<QiyeguanliyuanEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<QiyeguanliyuanEntity> wrapper);



}

