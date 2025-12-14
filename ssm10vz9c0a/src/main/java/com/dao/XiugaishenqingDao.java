package com.dao;

import com.entity.XiugaishenqingEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.XiugaishenqingVO;
import com.entity.view.XiugaishenqingView;


/**
 * 修改申请
 * 
 * @author 
 * @email 
 * @date 2025-05-06 12:40:56
 */
public interface XiugaishenqingDao extends BaseMapper<XiugaishenqingEntity> {
	
	List<XiugaishenqingVO> selectListVO(@Param("ew") Wrapper<XiugaishenqingEntity> wrapper);
	
	XiugaishenqingVO selectVO(@Param("ew") Wrapper<XiugaishenqingEntity> wrapper);
	
	List<XiugaishenqingView> selectListView(@Param("ew") Wrapper<XiugaishenqingEntity> wrapper);

	List<XiugaishenqingView> selectListView(Pagination page,@Param("ew") Wrapper<XiugaishenqingEntity> wrapper);

	
	XiugaishenqingView selectView(@Param("ew") Wrapper<XiugaishenqingEntity> wrapper);
	

}
