-- 更新就诊通知表，添加发送状态和接收状态字段
ALTER TABLE `jiuzhentongzhi` 
ADD COLUMN `fasong_zhuangtai` int(11) DEFAULT 0 COMMENT '发送状态 (0:待发送，1:已发送，2:发送失败)',
ADD COLUMN `jieshou_zhuangtai` int(11) DEFAULT 0 COMMENT '接收状态 (0:未接收，1:已接收，2:已读)';

-- 创建通知发送记录表
CREATE TABLE `tongzhi_fasong_jilu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `tongzhi_id` bigint(20) DEFAULT NULL COMMENT '通知 ID',
  `tongzhibianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '通知编号',
  `yonghu_zhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户账号',
  `yonghu_shouji` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户手机',
  `tongzhi_leixing` int(11) DEFAULT 1 COMMENT '通知类型 (1:预约成功通知，2:就诊前提醒，3:签到提醒)',
  `fasong_fangshi` int(11) DEFAULT 3 COMMENT '发送方式 (1:短信，2:站内信，3:两者都有)',
  `fasong_zhuangtai` int(11) DEFAULT 0 COMMENT '发送状态 (0:待发送，1:发送成功，2:发送失败)',
  `shibai_yuanyin` varchar(500) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '失败原因',
  `chongshi_cishu` int(11) DEFAULT 0 COMMENT '重试次数',
  `xiaci_shishi_shijian` datetime DEFAULT NULL COMMENT '下次重试时间',
  `fasong_shijian` datetime DEFAULT NULL COMMENT '发送时间',
  `jieshou_zhuangtai` int(11) DEFAULT 0 COMMENT '接收状态 (0:未接收，1:已接收，2:已读)',
  `yuedu_shijian` datetime DEFAULT NULL COMMENT '阅读时间',
  PRIMARY KEY (`id`),
  KEY `idx_tongzhi_id` (`tongzhi_id`),
  KEY `idx_yonghu_zhanghao` (`yonghu_zhanghao`),
  KEY `idx_fasong_zhuangtai` (`fasong_zhuangtai`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='通知发送记录';

-- 插入示例数据
INSERT INTO `tongzhi_fasong_jilu` VALUES 
(1, '2025-03-27 15:44:24', 11, '1743063594371', '11', '13623666666', 1, 3, 1, NULL, 0, NULL, '2025-03-27 16:19:54', 0, NULL);
