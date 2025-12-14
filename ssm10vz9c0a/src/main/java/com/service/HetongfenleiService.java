package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.HetongfenleiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.HetongfenleiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.HetongfenleiView;


/**
 * 合同分类
 *
 * @author 
 * @email 
 * @date 2025-05-06 12:40:55
 */
public interface HetongfenleiService extends IService<HetongfenleiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<HetongfenleiVO> selectListVO(Wrapper<HetongfenleiEntity> wrapper);
   	
   	HetongfenleiVO selectVO(@Param("ew") Wrapper<HetongfenleiEntity> wrapper);
   	
   	List<HetongfenleiView> selectListView(Wrapper<HetongfenleiEntity> wrapper);
   	
   	HetongfenleiView selectView(@Param("ew") Wrapper<HetongfenleiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<HetongfenleiEntity> wrapper);

   	

}

