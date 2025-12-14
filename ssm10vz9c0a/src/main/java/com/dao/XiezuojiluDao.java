package com.dao;

import com.entity.XiezuojiluEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.XiezuojiluVO;
import com.entity.view.XiezuojiluView;


/**
 * 协作记录
 * 
 * @author 
 * @email 
 * @date 2025-05-06 12:40:56
 */
public interface XiezuojiluDao extends BaseMapper<XiezuojiluEntity> {
	
	List<XiezuojiluVO> selectListVO(@Param("ew") Wrapper<XiezuojiluEntity> wrapper);
	
	XiezuojiluVO selectVO(@Param("ew") Wrapper<XiezuojiluEntity> wrapper);
	
	List<XiezuojiluView> selectListView(@Param("ew") Wrapper<XiezuojiluEntity> wrapper);

	List<XiezuojiluView> selectListView(Pagination page,@Param("ew") Wrapper<XiezuojiluEntity> wrapper);

	
	XiezuojiluView selectView(@Param("ew") Wrapper<XiezuojiluEntity> wrapper);
	

}
