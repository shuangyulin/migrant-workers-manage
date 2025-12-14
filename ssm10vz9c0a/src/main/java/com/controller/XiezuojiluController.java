package com.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import java.lang.*;
import java.math.*;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

import com.utils.ValidatorUtils;
import com.utils.DeSensUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;
import com.annotation.SysLog;

import com.entity.XiezuojiluEntity;
import com.entity.view.XiezuojiluView;

import com.service.XiezuojiluService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;

/**
 * 协作记录
 * 后端接口
 * @author 
 * @email 
 * @date 2025-05-06 12:40:56
 */
@RestController
@RequestMapping("/xiezuojilu")
public class XiezuojiluController {
    @Autowired
    private XiezuojiluService xiezuojiluService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,XiezuojiluEntity xiezuojilu,
		HttpServletRequest request){

		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("qiyeguanliyuan")) {
			xiezuojilu.setQiyezhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<XiezuojiluEntity> ew = new EntityWrapper<XiezuojiluEntity>();


        //查询结果
		PageUtils page = xiezuojiluService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, xiezuojilu), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }

    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,XiezuojiluEntity xiezuojilu,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<XiezuojiluEntity> ew = new EntityWrapper<XiezuojiluEntity>();

        //查询结果
		PageUtils page = xiezuojiluService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, xiezuojilu), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }


	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( XiezuojiluEntity xiezuojilu){
       	EntityWrapper<XiezuojiluEntity> ew = new EntityWrapper<XiezuojiluEntity>();
      	ew.allEq(MPUtil.allEQMapPre( xiezuojilu, "xiezuojilu"));
        return R.ok().put("data", xiezuojiluService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(XiezuojiluEntity xiezuojilu){
        EntityWrapper< XiezuojiluEntity> ew = new EntityWrapper< XiezuojiluEntity>();
 		ew.allEq(MPUtil.allEQMapPre( xiezuojilu, "xiezuojilu"));
		XiezuojiluView xiezuojiluView =  xiezuojiluService.selectView(ew);
		return R.ok("查询协作记录成功").put("data", xiezuojiluView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        XiezuojiluEntity xiezuojilu = xiezuojiluService.selectById(id);
        xiezuojilu = xiezuojiluService.selectView(new EntityWrapper<XiezuojiluEntity>().eq("id", id));
				Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(xiezuojilu,deSens);
        return R.ok().put("data", xiezuojilu);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        XiezuojiluEntity xiezuojilu = xiezuojiluService.selectById(id);
        xiezuojilu = xiezuojiluService.selectView(new EntityWrapper<XiezuojiluEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(xiezuojilu,deSens);
        return R.ok().put("data", xiezuojilu);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增协作记录")
    public R save(@RequestBody XiezuojiluEntity xiezuojilu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(xiezuojilu);

        xiezuojiluService.insert(xiezuojilu);
        return R.ok().put("data",xiezuojilu.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增协作记录")
    @RequestMapping("/add")
    public R add(@RequestBody XiezuojiluEntity xiezuojilu, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(xiezuojilu);

        xiezuojiluService.insert(xiezuojilu);
        return R.ok().put("data",xiezuojilu.getId());
    }




    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改协作记录")
    public R update(@RequestBody XiezuojiluEntity xiezuojilu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(xiezuojilu);
        //全部更新
        xiezuojiluService.updateById(xiezuojilu);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除协作记录")
    public R delete(@RequestBody Long[] ids){
        xiezuojiluService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
