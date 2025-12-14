package com.dao;

import com.entity.WugongrenyuanEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.WugongrenyuanVO;
import com.entity.view.WugongrenyuanView;


/**
 * 务工人员
 * 
 * @author 
 * @email 
 * @date 2025-05-06 12:40:55
 */
public interface WugongrenyuanDao extends BaseMapper<WugongrenyuanEntity> {
	
	List<WugongrenyuanVO> selectListVO(@Param("ew") Wrapper<WugongrenyuanEntity> wrapper);
	
	WugongrenyuanVO selectVO(@Param("ew") Wrapper<WugongrenyuanEntity> wrapper);
	
	List<WugongrenyuanView> selectListView(@Param("ew") Wrapper<WugongrenyuanEntity> wrapper);

	List<WugongrenyuanView> selectListView(Pagination page,@Param("ew") Wrapper<WugongrenyuanEntity> wrapper);

	
	WugongrenyuanView selectView(@Param("ew") Wrapper<WugongrenyuanEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params")Map<String, Object> params,@Param("ew") Wrapper<WugongrenyuanEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<WugongrenyuanEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<WugongrenyuanEntity> wrapper);

    List<Map<String, Object>> nianlingSectionStat(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<WugongrenyuanEntity> wrapper);


}
