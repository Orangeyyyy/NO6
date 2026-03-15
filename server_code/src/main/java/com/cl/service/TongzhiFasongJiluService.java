package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.entity.TongzhiFasongJiluEntity;
import com.cl.utils.PageUtils;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 通知发送记录服务接口
 */
public interface TongzhiFasongJiluService extends IService<TongzhiFasongJiluEntity> {
	
	PageUtils queryPage(Map<String, Object> params);
	
	/**
	 * 分页查询（带条件）
	 * @param params 参数
	 * @param wrapper 查询条件
	 * @return 分页结果
	 */
	PageUtils queryPage(Map<String, Object> params, Wrapper<TongzhiFasongJiluEntity> wrapper);
	
	/**
	 * 创建通知发送记录
	 * @param tongzhiId 通知 ID
	 * @param tongzhibianhao 通知编号
	 * @param yonghuZhanghao 用户账号
	 * @param yonghuShouji 用户手机
	 * @param tongzhiLeixing 通知类型
	 * @param fasongFangshi 发送方式
	 */
	void createFasongJilu(Long tongzhiId, String tongzhibianhao, String yonghuZhanghao, 
	                      String yonghuShouji, Integer tongzhiLeixing, Integer fasongFangshi);
	
	/**
	 * 更新发送状态为成功
	 * @param id 记录 ID
	 */
	void updateFasongSuccess(Long id);
	
	/**
	 * 更新发送状态为失败
	 * @param id 记录 ID
	 * @param shibaiYuanyin 失败原因
	 */
	void updateFasongFailed(Long id, String shibaiYuanyin);
	
	/**
	 * 获取待重试的通知记录
	 * @return 待重试的通知记录列表
	 */
	List<TongzhiFasongJiluEntity> getDaiChongshiJilu();
	
	/**
	 * 更新重试次数和下次重试时间
	 * @param id 记录 ID
	 * @param chongshiCishu 重试次数
	 * @param xiaciShishiShijian 下次重试时间
	 */
	void updateChongshiXinxi(Long id, Integer chongshiCishu, Date xiaciShishiShijian);
	
	/**
	 * 标记为已读
	 * @param id 记录 ID
	 */
	void markAsRead(Long id);
	
	/**
	 * 列表查询
	 * @param wrapper 查询条件
	 * @return 列表
	 */
	List<TongzhiFasongJiluEntity> selectListView(Wrapper<TongzhiFasongJiluEntity> wrapper);
	
	/**
	 * 查询详情
	 * @param wrapper 查询条件
	 * @return 实体
	 */
	TongzhiFasongJiluEntity selectView(Wrapper<TongzhiFasongJiluEntity> wrapper);
}
