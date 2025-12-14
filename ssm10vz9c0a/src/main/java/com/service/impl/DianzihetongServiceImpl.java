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


import com.dao.DianzihetongDao;
import com.entity.DianzihetongEntity;
import com.service.DianzihetongService;
import com.entity.vo.DianzihetongVO;
import com.entity.view.DianzihetongView;

@Service("dianzihetongService")
public class DianzihetongServiceImpl extends ServiceImpl<DianzihetongDao, DianzihetongEntity> implements DianzihetongService {
	

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DianzihetongEntity> page = this.selectPage(
                new Query<DianzihetongEntity>(params).getPage(),
                new EntityWrapper<DianzihetongEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DianzihetongEntity> wrapper) {
		  Page<DianzihetongView> page =new Query<DianzihetongView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<DianzihetongVO> selectListVO(Wrapper<DianzihetongEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DianzihetongVO selectVO(Wrapper<DianzihetongEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DianzihetongView> selectListView(Wrapper<DianzihetongEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DianzihetongView selectView(Wrapper<DianzihetongEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<DianzihetongEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<DianzihetongEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<DianzihetongEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }



}
