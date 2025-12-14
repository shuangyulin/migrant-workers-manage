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


import com.dao.XiezuojiluDao;
import com.entity.XiezuojiluEntity;
import com.service.XiezuojiluService;
import com.entity.vo.XiezuojiluVO;
import com.entity.view.XiezuojiluView;

@Service("xiezuojiluService")
public class XiezuojiluServiceImpl extends ServiceImpl<XiezuojiluDao, XiezuojiluEntity> implements XiezuojiluService {
	

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<XiezuojiluEntity> page = this.selectPage(
                new Query<XiezuojiluEntity>(params).getPage(),
                new EntityWrapper<XiezuojiluEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<XiezuojiluEntity> wrapper) {
		  Page<XiezuojiluView> page =new Query<XiezuojiluView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<XiezuojiluVO> selectListVO(Wrapper<XiezuojiluEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public XiezuojiluVO selectVO(Wrapper<XiezuojiluEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<XiezuojiluView> selectListView(Wrapper<XiezuojiluEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public XiezuojiluView selectView(Wrapper<XiezuojiluEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
