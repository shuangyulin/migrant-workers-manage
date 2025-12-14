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


import com.dao.XiugaishenqingDao;
import com.entity.XiugaishenqingEntity;
import com.service.XiugaishenqingService;
import com.entity.vo.XiugaishenqingVO;
import com.entity.view.XiugaishenqingView;

@Service("xiugaishenqingService")
public class XiugaishenqingServiceImpl extends ServiceImpl<XiugaishenqingDao, XiugaishenqingEntity> implements XiugaishenqingService {
	

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<XiugaishenqingEntity> page = this.selectPage(
                new Query<XiugaishenqingEntity>(params).getPage(),
                new EntityWrapper<XiugaishenqingEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<XiugaishenqingEntity> wrapper) {
		  Page<XiugaishenqingView> page =new Query<XiugaishenqingView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<XiugaishenqingVO> selectListVO(Wrapper<XiugaishenqingEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public XiugaishenqingVO selectVO(Wrapper<XiugaishenqingEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<XiugaishenqingView> selectListView(Wrapper<XiugaishenqingEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public XiugaishenqingView selectView(Wrapper<XiugaishenqingEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
