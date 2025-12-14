package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.JiufendiaojieDao;
import com.entity.JiufendiaojieEntity;
import com.service.JiufendiaojieService;
import com.entity.vo.JiufendiaojieVO;
import com.entity.view.JiufendiaojieView;

@Service("jiufendiaojieService")
public class JiufendiaojieServiceImpl extends ServiceImpl<JiufendiaojieDao, JiufendiaojieEntity> implements JiufendiaojieService {
	

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<JiufendiaojieEntity> page = this.selectPage(
                new Query<JiufendiaojieEntity>(params).getPage(),
                new EntityWrapper<JiufendiaojieEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<JiufendiaojieEntity> wrapper) {
		  Page<JiufendiaojieView> page =new Query<JiufendiaojieView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<JiufendiaojieVO> selectListVO(Wrapper<JiufendiaojieEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public JiufendiaojieVO selectVO(Wrapper<JiufendiaojieEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<JiufendiaojieView> selectListView(Wrapper<JiufendiaojieEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public JiufendiaojieView selectView(Wrapper<JiufendiaojieEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
