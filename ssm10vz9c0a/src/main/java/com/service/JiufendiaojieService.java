package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.JiufendiaojieEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.JiufendiaojieVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.JiufendiaojieView;


/**
 * 纠纷调解
 *
 * @author 
 * @email 
 * @date 2025-05-06 12:40:56
 */
public interface JiufendiaojieService extends IService<JiufendiaojieEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<JiufendiaojieVO> selectListVO(Wrapper<JiufendiaojieEntity> wrapper);
   	
   	JiufendiaojieVO selectVO(@Param("ew") Wrapper<JiufendiaojieEntity> wrapper);
   	
   	List<JiufendiaojieView> selectListView(Wrapper<JiufendiaojieEntity> wrapper);
   	
   	JiufendiaojieView selectView(@Param("ew") Wrapper<JiufendiaojieEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<JiufendiaojieEntity> wrapper);

   	

}

