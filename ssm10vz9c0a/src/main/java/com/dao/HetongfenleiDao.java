package com.dao;

import com.entity.HetongfenleiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.HetongfenleiVO;
import com.entity.view.HetongfenleiView;


/**
 * 合同分类
 * 
 * @author 
 * @email 
 * @date 2025-05-06 12:40:55
 */
public interface HetongfenleiDao extends BaseMapper<HetongfenleiEntity> {
	
	List<HetongfenleiVO> selectListVO(@Param("ew") Wrapper<HetongfenleiEntity> wrapper);
	
	HetongfenleiVO selectVO(@Param("ew") Wrapper<HetongfenleiEntity> wrapper);
	
	List<HetongfenleiView> selectListView(@Param("ew") Wrapper<HetongfenleiEntity> wrapper);

	List<HetongfenleiView> selectListView(Pagination page,@Param("ew") Wrapper<HetongfenleiEntity> wrapper);

	
	HetongfenleiView selectView(@Param("ew") Wrapper<HetongfenleiEntity> wrapper);
	

}
