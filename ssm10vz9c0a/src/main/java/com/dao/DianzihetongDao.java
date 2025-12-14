package com.dao;

import com.entity.DianzihetongEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.DianzihetongVO;
import com.entity.view.DianzihetongView;


/**
 * 电子合同
 * 
 * @author 
 * @email 
 * @date 2025-05-06 12:40:56
 */
public interface DianzihetongDao extends BaseMapper<DianzihetongEntity> {
	
	List<DianzihetongVO> selectListVO(@Param("ew") Wrapper<DianzihetongEntity> wrapper);
	
	DianzihetongVO selectVO(@Param("ew") Wrapper<DianzihetongEntity> wrapper);
	
	List<DianzihetongView> selectListView(@Param("ew") Wrapper<DianzihetongEntity> wrapper);

	List<DianzihetongView> selectListView(Pagination page,@Param("ew") Wrapper<DianzihetongEntity> wrapper);

	
	DianzihetongView selectView(@Param("ew") Wrapper<DianzihetongEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params")Map<String, Object> params,@Param("ew") Wrapper<DianzihetongEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<DianzihetongEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<DianzihetongEntity> wrapper);



}
