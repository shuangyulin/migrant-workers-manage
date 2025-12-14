package com.dao;

import com.entity.QiyeguanliyuanEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.QiyeguanliyuanVO;
import com.entity.view.QiyeguanliyuanView;


/**
 * 企业管理员
 * 
 * @author 
 * @email 
 * @date 2025-05-06 12:40:55
 */
public interface QiyeguanliyuanDao extends BaseMapper<QiyeguanliyuanEntity> {
	
	List<QiyeguanliyuanVO> selectListVO(@Param("ew") Wrapper<QiyeguanliyuanEntity> wrapper);
	
	QiyeguanliyuanVO selectVO(@Param("ew") Wrapper<QiyeguanliyuanEntity> wrapper);
	
	List<QiyeguanliyuanView> selectListView(@Param("ew") Wrapper<QiyeguanliyuanEntity> wrapper);

	List<QiyeguanliyuanView> selectListView(Pagination page,@Param("ew") Wrapper<QiyeguanliyuanEntity> wrapper);

	
	QiyeguanliyuanView selectView(@Param("ew") Wrapper<QiyeguanliyuanEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params")Map<String, Object> params,@Param("ew") Wrapper<QiyeguanliyuanEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<QiyeguanliyuanEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<QiyeguanliyuanEntity> wrapper);



}
