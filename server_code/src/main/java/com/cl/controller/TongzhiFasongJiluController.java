package com.cl.controller;

import java.util.*;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.cl.annotation.IgnoreAuth;
import com.cl.annotation.SysLog;

import com.cl.entity.TongzhiFasongJiluEntity;
import com.cl.service.TongzhiFasongJiluService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 通知发送记录
 * 后端接口
 * @author 
 * @email 
 * @date 2025-03-27 15:44:15
 */
@RestController
@RequestMapping("/tongzhifasongjilu")
public class TongzhiFasongJiluController {
    @Autowired
    private TongzhiFasongJiluService tongzhiFasongJiluService;

    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, TongzhiFasongJiluEntity tongzhiFasongJilu,
                  HttpServletRequest request){
        EntityWrapper<TongzhiFasongJiluEntity> ew = new EntityWrapper<TongzhiFasongJiluEntity>();
        
        PageUtils page = tongzhiFasongJiluService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, tongzhiFasongJilu), params), params));
        return R.ok().put("data", page);
    }

    /**
     * 前端列表
     */
    @IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params, TongzhiFasongJiluEntity tongzhiFasongJilu,
                  HttpServletRequest request){
        EntityWrapper<TongzhiFasongJiluEntity> ew = new EntityWrapper<TongzhiFasongJiluEntity>();
        
        PageUtils page = tongzhiFasongJiluService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, tongzhiFasongJilu), params), params));
        return R.ok().put("data", page);
    }

    /**
     * 列表
     */
    @RequestMapping("/lists")
    public R list(TongzhiFasongJiluEntity tongzhiFasongJilu){
        EntityWrapper<TongzhiFasongJiluEntity> ew = new EntityWrapper<TongzhiFasongJiluEntity>();
        ew.allEq(MPUtil.allEQMapPre(tongzhiFasongJilu, "tongzhifasongjilu")); 
        return R.ok().put("data", tongzhiFasongJiluService.selectListView(ew));
    }

    /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(TongzhiFasongJiluEntity tongzhiFasongJilu){
        EntityWrapper<TongzhiFasongJiluEntity> ew = new EntityWrapper<TongzhiFasongJiluEntity>();
        ew.allEq(MPUtil.allEQMapPre(tongzhiFasongJilu, "tongzhifasongjilu")); 
        TongzhiFasongJiluEntity tongzhiFasongJiluView = tongzhiFasongJiluService.selectView(ew);
        return R.ok("查询通知发送记录成功").put("data", tongzhiFasongJiluView);
    }
    
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        TongzhiFasongJiluEntity tongzhiFasongJilu = tongzhiFasongJiluService.selectById(id);
        return R.ok().put("data", tongzhiFasongJilu);
    }

    /**
     * 前端详情
     */
    @IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        TongzhiFasongJiluEntity tongzhiFasongJilu = tongzhiFasongJiluService.selectById(id);
        return R.ok().put("data", tongzhiFasongJilu);
    }

    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增通知发送记录")
    public R save(@RequestBody TongzhiFasongJiluEntity tongzhiFasongJilu, HttpServletRequest request){
        tongzhiFasongJiluService.insert(tongzhiFasongJilu);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增通知发送记录")
    @RequestMapping("/add")
    public R add(@RequestBody TongzhiFasongJiluEntity tongzhiFasongJilu, HttpServletRequest request){
        tongzhiFasongJiluService.insert(tongzhiFasongJilu);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改通知发送记录")
    public R update(@RequestBody TongzhiFasongJiluEntity tongzhiFasongJilu, HttpServletRequest request){
        tongzhiFasongJiluService.updateById(tongzhiFasongJilu);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除通知发送记录")
    public R delete(@RequestBody Long[] ids){
        tongzhiFasongJiluService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
    /**
     * 标记为已读
     */
    @RequestMapping("/markAsRead/{id}")
    @SysLog("标记通知为已读")
    public R markAsRead(@PathVariable("id") Long id){
        tongzhiFasongJiluService.markAsRead(id);
        return R.ok();
    }
    
    /**
     * 获取用户未读通知数量
     */
    @RequestMapping("/unreadCount")
    public R unreadCount(HttpServletRequest request){
        String tableName = request.getSession().getAttribute("tableName").toString();
        String username = (String)request.getSession().getAttribute("username");
        
        EntityWrapper<TongzhiFasongJiluEntity> ew = new EntityWrapper<TongzhiFasongJiluEntity>();
        if(tableName.equals("yonghu")) {
            ew.eq("yonghu_zhanghao", username);
        }
        ew.eq("jieshou_zhuangtai", 0); // 未接收
        
        int count = tongzhiFasongJiluService.selectCount(ew);
        return R.ok().put("data", count);
    }
    
    /**
     * 手动重试发送
     */
    @RequestMapping("/retry/{id}")
    @SysLog("重试发送通知")
    public R retry(@PathVariable("id") Long id){
        try {
            TongzhiFasongJiluEntity record = tongzhiFasongJiluService.selectById(id);
            if (record == null) {
                return R.error("记录不存在");
            }
            
            // 获取就诊通知
            com.cl.entity.JiuzhentongzhiEntity jiuzhentongzhi = 
                jiuzhentongzhiService.selectById(record.getTongzhiId());
            if (jiuzhentongzhi == null) {
                return R.error("就诊通知不存在");
            }
            
            // 重新发送
            boolean success = sendSms(record.getYonghuShouji(), jiuzhentongzhi);
            
            if (success) {
                tongzhiFasongJiluService.updateFasongSuccess(id);
                
                jiuzhentongzhi.setFasongZhuangtai(1);
                jiuzhentongzhiService.updateById(jiuzhentongzhi);
                
                return R.ok("重试成功");
            } else {
                throw new Exception("短信发送失败");
            }
        } catch (Exception e) {
            tongzhiFasongJiluService.updateFasongFailed(id, e.getMessage());
            return R.error("重试失败：" + e.getMessage());
        }
    }
    
    /**
     * 发送短信（模拟实现）
     */
    private boolean sendSms(String shouji, com.cl.entity.JiuzhentongzhiEntity jiuzhentongzhi) {
        try {
            // TODO: 这里应该调用实际的短信服务商 API
            System.out.println("发送短信到：" + shouji);
            System.out.println("就诊时间：" + jiuzhentongzhi.getJiuzhenshijian());
            System.out.println("通知内容：您已成功预约，就诊时间为" + jiuzhentongzhi.getJiuzhenshijian() + "，请准时就诊。");
            
            // 模拟成功率 90%
            return Math.random() > 0.1;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Autowired
    private com.cl.service.JiuzhentongzhiService jiuzhentongzhiService;
}
