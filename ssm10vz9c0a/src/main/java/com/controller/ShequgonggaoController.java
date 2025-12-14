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

import com.entity.ShequgonggaoEntity;
import com.entity.view.ShequgonggaoView;

import com.service.ShequgonggaoService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;

/**
 * 社区公告
 * 后端接口
 * @author 
 * @email 
 * @date 2025-05-06 12:40:55
 */
@RestController
@RequestMapping("/shequgonggao")
public class ShequgonggaoController {
    @Autowired
    private ShequgonggaoService shequgonggaoService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ShequgonggaoEntity shequgonggao,
		HttpServletRequest request){

        //设置查询条件
        EntityWrapper<ShequgonggaoEntity> ew = new EntityWrapper<ShequgonggaoEntity>();


        //查询结果
		PageUtils page = shequgonggaoService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, shequgonggao), params), params));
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
    public R list(@RequestParam Map<String, Object> params,ShequgonggaoEntity shequgonggao,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<ShequgonggaoEntity> ew = new EntityWrapper<ShequgonggaoEntity>();

        //查询结果
		PageUtils page = shequgonggaoService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, shequgonggao), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }


	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ShequgonggaoEntity shequgonggao){
       	EntityWrapper<ShequgonggaoEntity> ew = new EntityWrapper<ShequgonggaoEntity>();
      	ew.allEq(MPUtil.allEQMapPre( shequgonggao, "shequgonggao"));
        return R.ok().put("data", shequgonggaoService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ShequgonggaoEntity shequgonggao){
        EntityWrapper< ShequgonggaoEntity> ew = new EntityWrapper< ShequgonggaoEntity>();
 		ew.allEq(MPUtil.allEQMapPre( shequgonggao, "shequgonggao"));
		ShequgonggaoView shequgonggaoView =  shequgonggaoService.selectView(ew);
		return R.ok("查询社区公告成功").put("data", shequgonggaoView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ShequgonggaoEntity shequgonggao = shequgonggaoService.selectById(id);
        shequgonggao = shequgonggaoService.selectView(new EntityWrapper<ShequgonggaoEntity>().eq("id", id));
				Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(shequgonggao,deSens);
        return R.ok().put("data", shequgonggao);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ShequgonggaoEntity shequgonggao = shequgonggaoService.selectById(id);
        shequgonggao = shequgonggaoService.selectView(new EntityWrapper<ShequgonggaoEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(shequgonggao,deSens);
        return R.ok().put("data", shequgonggao);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增社区公告")
    public R save(@RequestBody ShequgonggaoEntity shequgonggao, HttpServletRequest request){
        //ValidatorUtils.validateEntity(shequgonggao);

        shequgonggaoService.insert(shequgonggao);
        return R.ok().put("data",shequgonggao.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增社区公告")
    @RequestMapping("/add")
    public R add(@RequestBody ShequgonggaoEntity shequgonggao, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(shequgonggao);

        shequgonggaoService.insert(shequgonggao);
        return R.ok().put("data",shequgonggao.getId());
    }




    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改社区公告")
    public R update(@RequestBody ShequgonggaoEntity shequgonggao, HttpServletRequest request){
        //ValidatorUtils.validateEntity(shequgonggao);
        //全部更新
        shequgonggaoService.updateById(shequgonggao);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除社区公告")
    public R delete(@RequestBody Long[] ids){
        shequgonggaoService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
