package com.cl.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.baomidou.mybatisplus.enums.IdType;


/**
 * 通知发送记录
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2025-03-27 15:44:15
 */
@TableName("tongzhi_fasong_jilu")
public class TongzhiFasongJiluEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public TongzhiFasongJiluEntity() {
		
	}
	
	public TongzhiFasongJiluEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (IllegalAccessException | InvocationTargetException e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * 主键 id
	 */
	@TableId(type = IdType.AUTO)
	private Long id;
	/**
	 * 通知 ID
	 */
	private Long tongzhiId;
	
	/**
	 * 通知编号
	 */
	private String tongzhibianhao;
	
	/**
	 * 用户账号
	 */
	private String yonghuZhanghao;
	
	/**
	 * 用户手机
	 */
	private String yonghuShouji;
	
	/**
	 * 通知类型 (1:预约成功通知，2:就诊前提醒，3:签到提醒)
	 */
	private Integer tongzhiLeixing;
	
	/**
	 * 发送方式 (1:短信，2:站内信，3:两者都有)
	 */
	private Integer fasongFangshi;
	
	/**
	 * 发送状态 (0:待发送，1:发送成功，2:发送失败)
	 */
	private Integer fasongZhuangtai;
	
	/**
	 * 失败原因
	 */
	private String shibaiYuanyin;
	
	/**
	 * 重试次数
	 */
	private Integer chongshiCishu;
	
	/**
	 * 下次重试时间
	 */
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date xiaciShishiShijian;
	
	/**
	 * 发送时间
	 */
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date fasongShijian;
	
	/**
	 * 接收状态 (0:未接收，1:已接收，2:已读)
	 */
	private Integer jieshouZhuangtai;
	
	/**
	 * 阅读时间
	 */
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date yueduShijian;


	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

	public Date getAddtime() {
		return addtime;
	}
	public void setAddtime(Date addtime) {
		this.addtime = addtime;
	}
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	/**
	 * 设置：通知 ID
	 */
	public void setTongzhiId(Long tongzhiId) {
		this.tongzhiId = tongzhiId;
	}
	/**
	 * 获取：通知 ID
	 */
	public Long getTongzhiId() {
		return tongzhiId;
	}
	/**
	 * 设置：通知编号
	 */
	public void setTongzhibianhao(String tongzhibianhao) {
		this.tongzhibianhao = tongzhibianhao;
	}
	/**
	 * 获取：通知编号
	 */
	public String getTongzhibianhao() {
		return tongzhibianhao;
	}
	/**
	 * 设置：用户账号
	 */
	public void setYonghuZhanghao(String yonghuZhanghao) {
		this.yonghuZhanghao = yonghuZhanghao;
	}
	/**
	 * 获取：用户账号
	 */
	public String getYonghuZhanghao() {
		return yonghuZhanghao;
	}
	/**
	 * 设置：用户手机
	 */
	public void setYonghuShouji(String yonghuShouji) {
		this.yonghuShouji = yonghuShouji;
	}
	/**
	 * 获取：用户手机
	 */
	public String getYonghuShouji() {
		return yonghuShouji;
	}
	/**
	 * 设置：通知类型
	 */
	public void setTongzhiLeixing(Integer tongzhiLeixing) {
		this.tongzhiLeixing = tongzhiLeixing;
	}
	/**
	 * 获取：通知类型
	 */
	public Integer getTongzhiLeixing() {
		return tongzhiLeixing;
	}
	/**
	 * 设置：发送方式
	 */
	public void setFasongFangshi(Integer fasongFangshi) {
		this.fasongFangshi = fasongFangshi;
	}
	/**
	 * 获取：发送方式
	 */
	public Integer getFasongFangshi() {
		return fasongFangshi;
	}
	/**
	 * 设置：发送状态
	 */
	public void setFasongZhuangtai(Integer fasongZhuangtai) {
		this.fasongZhuangtai = fasongZhuangtai;
	}
	/**
	 * 获取：发送状态
	 */
	public Integer getFasongZhuangtai() {
		return fasongZhuangtai;
	}
	/**
	 * 设置：失败原因
	 */
	public void setShibaiYuanyin(String shibaiYuanyin) {
		this.shibaiYuanyin = shibaiYuanyin;
	}
	/**
	 * 获取：失败原因
	 */
	public String getShibaiYuanyin() {
		return shibaiYuanyin;
	}
	/**
	 * 设置：重试次数
	 */
	public void setChongshiCishu(Integer chongshiCishu) {
		this.chongshiCishu = chongshiCishu;
	}
	/**
	 * 获取：重试次数
	 */
	public Integer getChongshiCishu() {
		return chongshiCishu;
	}
	/**
	 * 设置：下次重试时间
	 */
	public void setXiaciShishiShijian(Date xiaciShishiShijian) {
		this.xiaciShishiShijian = xiaciShishiShijian;
	}
	/**
	 * 获取：下次重试时间
	 */
	public Date getXiaciShishiShijian() {
		return xiaciShishiShijian;
	}
	/**
	 * 设置：发送时间
	 */
	public void setFasongShijian(Date fasongShijian) {
		this.fasongShijian = fasongShijian;
	}
	/**
	 * 获取：发送时间
	 */
	public Date getFasongShijian() {
		return fasongShijian;
	}
	/**
	 * 设置：接收状态
	 */
	public void setJieshouZhuangtai(Integer jieshouZhuangtai) {
		this.jieshouZhuangtai = jieshouZhuangtai;
	}
	/**
	 * 获取：接收状态
	 */
	public Integer getJieshouZhuangtai() {
		return jieshouZhuangtai;
	}
	/**
	 * 设置：阅读时间
	 */
	public void setYueduShijian(Date yueduShijian) {
		this.yueduShijian = yueduShijian;
	}
	/**
	 * 获取：阅读时间
	 */
	public Date getYueduShijian() {
		return yueduShijian;
	}

}
