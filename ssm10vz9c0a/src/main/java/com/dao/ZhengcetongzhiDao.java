package com.dao;

import com.entity.ZhengcetongzhiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.ZhengcetongzhiVO;
import com.entity.view.ZhengcetongzhiView;


/**
 * 政策通知
 * 
 * @author 
 * @email 
 * @date 2025-05-06 12:40:56
 */
public interface ZhengcetongzhiDao extends BaseMapper<ZhengcetongzhiEntity> {
	
	List<ZhengcetongzhiVO> selectListVO(@Param("ew") Wrapper<ZhengcetongzhiEntity> wrapper);
	
	ZhengcetongzhiVO selectVO(@Param("ew") Wrapper<ZhengcetongzhiEntity> wrapper);
	
	List<ZhengcetongzhiView> selectListView(@Param("ew") Wrapper<ZhengcetongzhiEntity> wrapper);

	List<ZhengcetongzhiView> selectListView(Pagination page,@Param("ew") Wrapper<ZhengcetongzhiEntity> wrapper);

	
	ZhengcetongzhiView selectView(@Param("ew") Wrapper<ZhengcetongzhiEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params")Map<String, Object> params,@Param("ew") Wrapper<ZhengcetongzhiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<ZhengcetongzhiEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<ZhengcetongzhiEntity> wrapper);


    List<Map<String, Object>> qiyemingchengzhixingzhuangtaiTypeStat(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<ZhengcetongzhiEntity> wrapper);

}
