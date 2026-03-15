package com.cl.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;
import java.util.Date;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;


import com.cl.dao.TongzhiFasongJiluDao;
import com.cl.entity.TongzhiFasongJiluEntity;
import com.cl.service.TongzhiFasongJiluService;

@Service("tongzhiFasongJiluService")
public class TongzhiFasongJiluServiceImpl extends ServiceImpl<TongzhiFasongJiluDao, TongzhiFasongJiluEntity> implements TongzhiFasongJiluService {
	
	@Override
	public PageUtils queryPage(Map<String, Object> params) {
		Page<TongzhiFasongJiluEntity> page = this.selectPage(
				new Query<TongzhiFasongJiluEntity>(params).getPage(),
				new EntityWrapper<TongzhiFasongJiluEntity>()
		);
		return new PageUtils(page);
	}
	
	@Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<TongzhiFasongJiluEntity> wrapper) {
		Page<TongzhiFasongJiluEntity> page = this.selectPage(
				new Query<TongzhiFasongJiluEntity>(params).getPage(),
				wrapper
		);
		return new PageUtils(page);
	}
	
	@Override
	public List<TongzhiFasongJiluEntity> selectListView(Wrapper<TongzhiFasongJiluEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}
	
	@Override
	public TongzhiFasongJiluEntity selectView(Wrapper<TongzhiFasongJiluEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	@Override
	public void createFasongJilu(Long tongzhiId, String tongzhibianhao, String yonghuZhanghao, 
	                             String yonghuShouji, Integer tongzhiLeixing, Integer fasongFangshi) {
		TongzhiFasongJiluEntity entity = new TongzhiFasongJiluEntity();
		entity.setTongzhiId(tongzhiId);
		entity.setTongzhibianhao(tongzhibianhao);
		entity.setYonghuZhanghao(yonghuZhanghao);
		entity.setYonghuShouji(yonghuShouji);
		entity.setTongzhiLeixing(tongzhiLeixing);
		entity.setFasongFangshi(fasongFangshi);
		entity.setFasongZhuangtai(0); // 待发送
		entity.setJieshouZhuangtai(0); // 未接收
		entity.setChongshiCishu(0);
		entity.setAddtime(new Date());
		this.insert(entity);
	}
	
	@Override
	public void updateFasongSuccess(Long id) {
		TongzhiFasongJiluEntity entity = this.selectById(id);
		entity.setFasongZhuangtai(1); // 发送成功
		entity.setFasongShijian(new Date());
		this.updateById(entity);
	}
	
	@Override
	public void updateFasongFailed(Long id, String shibaiYuanyin) {
		TongzhiFasongJiluEntity entity = this.selectById(id);
		entity.setFasongZhuangtai(2); // 发送失败
		entity.setShibaiYuanyin(shibaiYuanyin);
		entity.setChongshiCishu(entity.getChongshiCishu() + 1);
		
		// 计算下次重试时间 (指数退避：1 分钟，5 分钟，15 分钟，30 分钟，1 小时)
		int[] delays = {1, 5, 15, 30, 60};
		int delayIndex = Math.min(entity.getChongshiCishu() - 1, delays.length - 1);
		int delayMinutes = delays[delayIndex];
		
		Date xiaciShishiShijian = new Date(System.currentTimeMillis() + delayMinutes * 60 * 1000);
		entity.setXiaciShishiShijian(xiaciShishiShijian);
		
		this.updateById(entity);
	}
	
	@Override
	public List<TongzhiFasongJiluEntity> getDaiChongshiJilu() {
		EntityWrapper<TongzhiFasongJiluEntity> ew = new EntityWrapper<TongzhiFasongJiluEntity>();
		ew.eq("fasong_zhuangtai", 2) // 发送失败
		  .lt("xiaci_shishi_shijian", new Date()) // 下次重试时间已到
		  .lt("chongshi_cishu", 5); // 重试次数不超过 5 次
		return this.selectList(ew);
	}
	
	@Override
	public void updateChongshiXinxi(Long id, Integer chongshiCishu, Date xiaciShishiShijian) {
		TongzhiFasongJiluEntity entity = this.selectById(id);
		entity.setChongshiCishu(chongshiCishu);
		entity.setXiaciShishiShijian(xiaciShishiShijian);
		this.updateById(entity);
	}
	
	@Override
	public void markAsRead(Long id) {
		TongzhiFasongJiluEntity entity = this.selectById(id);
		entity.setJieshouZhuangtai(2); // 已读
		entity.setYueduShijian(new Date());
		this.updateById(entity);
	}
}
