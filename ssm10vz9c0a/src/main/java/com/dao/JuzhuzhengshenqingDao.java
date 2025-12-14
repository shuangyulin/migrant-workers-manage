package com.dao;

import com.entity.JuzhuzhengshenqingEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.JuzhuzhengshenqingVO;
import com.entity.view.JuzhuzhengshenqingView;


/**
 * 居住证申请
 * 
 * @author 
 * @email 
 * @date 2025-05-06 12:40:56
 */
public interface JuzhuzhengshenqingDao extends BaseMapper<JuzhuzhengshenqingEntity> {
	
	List<JuzhuzhengshenqingVO> selectListVO(@Param("ew") Wrapper<JuzhuzhengshenqingEntity> wrapper);
	
	JuzhuzhengshenqingVO selectVO(@Param("ew") Wrapper<JuzhuzhengshenqingEntity> wrapper);
	
	List<JuzhuzhengshenqingView> selectListView(@Param("ew") Wrapper<JuzhuzhengshenqingEntity> wrapper);

	List<JuzhuzhengshenqingView> selectListView(Pagination page,@Param("ew") Wrapper<JuzhuzhengshenqingEntity> wrapper);

	
	JuzhuzhengshenqingView selectView(@Param("ew") Wrapper<JuzhuzhengshenqingEntity> wrapper);
	

}
