package com.cl.dao;

import com.cl.entity.TongzhiFasongJiluEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 通知发送记录 DAO
 */
@Mapper
public interface TongzhiFasongJiluDao extends BaseMapper<TongzhiFasongJiluEntity> {
	
	/**
	 * 列表查询
	 * @param wrapper 查询条件
	 * @return 列表
	 */
	List<TongzhiFasongJiluEntity> selectListView(@Param("ew") Wrapper<TongzhiFasongJiluEntity> wrapper);

	/**
	 * 列表查询（分页）
	 * @param page 分页对象
	 * @param wrapper 查询条件
	 * @return 列表
	 */
	List<TongzhiFasongJiluEntity> selectListView(Pagination page, @Param("ew") Wrapper<TongzhiFasongJiluEntity> wrapper);
	
	/**
	 * 查询详情
	 * @param wrapper 查询条件
	 * @return 实体
	 */
	TongzhiFasongJiluEntity selectView(@Param("ew") Wrapper<TongzhiFasongJiluEntity> wrapper);
}
