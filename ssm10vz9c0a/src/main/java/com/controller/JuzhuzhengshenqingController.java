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

import com.entity.JuzhuzhengshenqingEntity;
import com.entity.view.JuzhuzhengshenqingView;

import com.service.JuzhuzhengshenqingService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;

/**
 * 居住证申请
 * 后端接口
 * @author 
 * @email 
 * @date 2025-05-06 12:40:56
 */
@RestController
@RequestMapping("/juzhuzhengshenqing")
public class JuzhuzhengshenqingController {
    @Autowired
    private JuzhuzhengshenqingService juzhuzhengshenqingService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,JuzhuzhengshenqingEntity juzhuzhengshenqing,
		HttpServletRequest request){

		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("wugongrenyuan")) {
			juzhuzhengshenqing.setZhanghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("qiyeguanliyuan")) {
			juzhuzhengshenqing.setQiyezhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<JuzhuzhengshenqingEntity> ew = new EntityWrapper<JuzhuzhengshenqingEntity>();


        //查询结果
		PageUtils page = juzhuzhengshenqingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, juzhuzhengshenqing), params), params));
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
    public R list(@RequestParam Map<String, Object> params,JuzhuzhengshenqingEntity juzhuzhengshenqing,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<JuzhuzhengshenqingEntity> ew = new EntityWrapper<JuzhuzhengshenqingEntity>();

        //查询结果
		PageUtils page = juzhuzhengshenqingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, juzhuzhengshenqing), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }


	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( JuzhuzhengshenqingEntity juzhuzhengshenqing){
       	EntityWrapper<JuzhuzhengshenqingEntity> ew = new EntityWrapper<JuzhuzhengshenqingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( juzhuzhengshenqing, "juzhuzhengshenqing"));
        return R.ok().put("data", juzhuzhengshenqingService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(JuzhuzhengshenqingEntity juzhuzhengshenqing){
        EntityWrapper< JuzhuzhengshenqingEntity> ew = new EntityWrapper< JuzhuzhengshenqingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( juzhuzhengshenqing, "juzhuzhengshenqing"));
		JuzhuzhengshenqingView juzhuzhengshenqingView =  juzhuzhengshenqingService.selectView(ew);
		return R.ok("查询居住证申请成功").put("data", juzhuzhengshenqingView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        JuzhuzhengshenqingEntity juzhuzhengshenqing = juzhuzhengshenqingService.selectById(id);
        juzhuzhengshenqing = juzhuzhengshenqingService.selectView(new EntityWrapper<JuzhuzhengshenqingEntity>().eq("id", id));
				Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(juzhuzhengshenqing,deSens);
        return R.ok().put("data", juzhuzhengshenqing);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        JuzhuzhengshenqingEntity juzhuzhengshenqing = juzhuzhengshenqingService.selectById(id);
        juzhuzhengshenqing = juzhuzhengshenqingService.selectView(new EntityWrapper<JuzhuzhengshenqingEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(juzhuzhengshenqing,deSens);
        return R.ok().put("data", juzhuzhengshenqing);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增居住证申请")
    public R save(@RequestBody JuzhuzhengshenqingEntity juzhuzhengshenqing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(juzhuzhengshenqing);

        juzhuzhengshenqingService.insert(juzhuzhengshenqing);
        return R.ok().put("data",juzhuzhengshenqing.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增居住证申请")
    @RequestMapping("/add")
    public R add(@RequestBody JuzhuzhengshenqingEntity juzhuzhengshenqing, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(juzhuzhengshenqing);

        juzhuzhengshenqingService.insert(juzhuzhengshenqing);
        return R.ok().put("data",juzhuzhengshenqing.getId());
    }




    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改居住证申请")
    public R update(@RequestBody JuzhuzhengshenqingEntity juzhuzhengshenqing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(juzhuzhengshenqing);
        //全部更新
        juzhuzhengshenqingService.updateById(juzhuzhengshenqing);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    @SysLog("审核居住证申请")
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<JuzhuzhengshenqingEntity> list = new ArrayList<JuzhuzhengshenqingEntity>();
        for(Long id : ids) {
            JuzhuzhengshenqingEntity juzhuzhengshenqing = juzhuzhengshenqingService.selectById(id);
            juzhuzhengshenqing.setSfsh(sfsh);
            juzhuzhengshenqing.setShhf(shhf);
            list.add(juzhuzhengshenqing);
        }
        juzhuzhengshenqingService.updateBatchById(list);
        return R.ok();
    }



    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除居住证申请")
    public R delete(@RequestBody Long[] ids){
        juzhuzhengshenqingService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
