package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.ZhengcetongzhiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.ZhengcetongzhiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.ZhengcetongzhiView;


/**
 * 政策通知
 *
 * @author 
 * @email 
 * @date 2025-05-06 12:40:56
 */
public interface ZhengcetongzhiService extends IService<ZhengcetongzhiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ZhengcetongzhiVO> selectListVO(Wrapper<ZhengcetongzhiEntity> wrapper);
   	
   	ZhengcetongzhiVO selectVO(@Param("ew") Wrapper<ZhengcetongzhiEntity> wrapper);
   	
   	List<ZhengcetongzhiView> selectListView(Wrapper<ZhengcetongzhiEntity> wrapper);
   	
   	ZhengcetongzhiView selectView(@Param("ew") Wrapper<ZhengcetongzhiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ZhengcetongzhiEntity> wrapper);

   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<ZhengcetongzhiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<ZhengcetongzhiEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<ZhengcetongzhiEntity> wrapper);


    List<Map<String, Object>> qiyemingchengzhixingzhuangtaiTypeStat(Map<String, Object> params,Wrapper<ZhengcetongzhiEntity> wrapper);

}

