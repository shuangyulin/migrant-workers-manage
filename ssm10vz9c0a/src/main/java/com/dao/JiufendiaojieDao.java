package com.dao;

import com.entity.JiufendiaojieEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.JiufendiaojieVO;
import com.entity.view.JiufendiaojieView;


/**
 * 纠纷调解
 * 
 * @author 
 * @email 
 * @date 2025-05-06 12:40:56
 */
public interface JiufendiaojieDao extends BaseMapper<JiufendiaojieEntity> {
	
	List<JiufendiaojieVO> selectListVO(@Param("ew") Wrapper<JiufendiaojieEntity> wrapper);
	
	JiufendiaojieVO selectVO(@Param("ew") Wrapper<JiufendiaojieEntity> wrapper);
	
	List<JiufendiaojieView> selectListView(@Param("ew") Wrapper<JiufendiaojieEntity> wrapper);

	List<JiufendiaojieView> selectListView(Pagination page,@Param("ew") Wrapper<JiufendiaojieEntity> wrapper);

	
	JiufendiaojieView selectView(@Param("ew") Wrapper<JiufendiaojieEntity> wrapper);
	

}
