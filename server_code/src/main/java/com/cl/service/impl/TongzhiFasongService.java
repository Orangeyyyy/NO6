package com.cl.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cl.entity.JiuzhentongzhiEntity;
import com.cl.entity.TongzhiFasongJiluEntity;
import com.cl.service.JiuzhentongzhiService;
import com.cl.service.TongzhiFasongJiluService;

import java.util.Date;
import java.util.List;

/**
 * 通知发送服务
 */
@Service
public class TongzhiFasongService {
	
	@Autowired
	private TongzhiFasongJiluService tongzhiFasongJiluService;
	
	@Autowired
	private JiuzhentongzhiService jiuzhentongzhiService;
	
	/**
	 * 立即发送通知（预约成功后调用）
	 * @param jiuzhentongzhi 就诊通知实体
	 */
	@Transactional
	public void fasongTongzhi(JiuzhentongzhiEntity jiuzhentongzhi) {
		try {
			// 创建通知发送记录
			tongzhiFasongJiluService.createFasongJilu(
				jiuzhentongzhi.getId(),
				jiuzhentongzhi.getTongzhibianhao(),
				jiuzhentongzhi.getZhanghao(),
				jiuzhentongzhi.getShouji(),
				1, // 预约成功通知
				3  // 短信 + 站内信
			);
			
			// 模拟发送短信
			boolean success = sendSms(jiuzhentongzhi.getShouji(), jiuzhentongzhi);
			
			if (success) {
				// 更新发送记录为成功
				List<TongzhiFasongJiluEntity> records = tongzhiFasongJiluService.selectList(
					new com.baomidou.mybatisplus.mapper.EntityWrapper<TongzhiFasongJiluEntity>()
						.eq("tongzhi_id", jiuzhentongzhi.getId())
						.eq("fasong_zhuangtai", 0)
				);
				if (!records.isEmpty()) {
					tongzhiFasongJiluService.updateFasongSuccess(records.get(0).getId());
				}
				
				// 更新通知表的发送状态
				jiuzhentongzhi.setFasongZhuangtai(1);
				jiuzhentongzhiService.updateById(jiuzhentongzhi);
			} else {
				throw new Exception("短信发送失败");
			}
		} catch (Exception e) {
			// 更新发送记录为失败
			List<TongzhiFasongJiluEntity> records = tongzhiFasongJiluService.selectList(
				new com.baomidou.mybatisplus.mapper.EntityWrapper<TongzhiFasongJiluEntity>()
					.eq("tongzhi_id", jiuzhentongzhi.getId())
					.eq("fasong_zhuangtai", 0)
			);
			if (!records.isEmpty()) {
				tongzhiFasongJiluService.updateFasongFailed(records.get(0).getId(), e.getMessage());
			}
			
			// 更新通知表的发送状态
			jiuzhentongzhi.setFasongZhuangtai(2);
			jiuzhentongzhiService.updateById(jiuzhentongzhi);
		}
	}
	
	/**
	 * 定时重试失败的通知（每 5 分钟执行一次）
	 */
	@Scheduled(fixedRate = 300000) // 5 分钟
	@Transactional
	public void chongshiShibaiTongzhi() {
		List<TongzhiFasongJiluEntity> daiChongshiJilu = tongzhiFasongJiluService.getDaiChongshiJilu();
		
		for (TongzhiFasongJiluEntity record : daiChongshiJilu) {
			try {
				// 获取就诊通知
				JiuzhentongzhiEntity jiuzhentongzhi = jiuzhentongzhiService.selectById(record.getTongzhiId());
				if (jiuzhentongzhi == null) {
					continue;
				}
				
				// 重新发送
				boolean success = sendSms(record.getYonghuShouji(), jiuzhentongzhi);
				
				if (success) {
					tongzhiFasongJiluService.updateFasongSuccess(record.getId());
					
					jiuzhentongzhi.setFasongZhuangtai(1);
					jiuzhentongzhiService.updateById(jiuzhentongzhi);
				} else {
					throw new Exception("短信发送失败");
				}
			} catch (Exception e) {
				tongzhiFasongJiluService.updateFasongFailed(record.getId(), e.getMessage());
			}
		}
	}
	
	/**
	 * 发送短信（模拟实现）
	 * @param shouji 手机号
	 * @param jiuzhentongzhi 就诊通知
	 * @return 发送是否成功
	 */
	private boolean sendSms(String shouji, JiuzhentongzhiEntity jiuzhentongzhi) {
		try {
			// TODO: 这里应该调用实际的短信服务商 API
			// 例如：阿里云短信、腾讯云短信等
			// 示例代码：
			// SmsSendRequest request = new SmsSendRequest();
			// request.setPhoneNumber(shouji);
			// request.setContent("您已成功预约，就诊时间：" + jiuzhentongzhi.getJiuzhenshijian());
			// smsClient.send(request);
			
			// 模拟发送（实际使用时请替换为真实短信 API）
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
	
	/**
	 * 发送站内信
	 * @param yonghuZhanghao 用户账号
	 * @param jiuzhentongzhi 就诊通知
	 */
	public void sendZhanneiXin(String yonghuZhanghao, JiuzhentongzhiEntity jiuzhentongzhi) {
		// TODO: 实现站内信发送逻辑
		// 可以在 messages 表中创建记录
		System.out.println("发送站内信给：" + yonghuZhanghao);
		System.out.println("通知内容：您已成功预约，就诊时间为" + jiuzhentongzhi.getJiuzhenshijian());
	}
}
