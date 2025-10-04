package com.cms.mapper.Deal;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.springframework.data.repository.query.Param;

import com.cms.entity.Deal.DealBean;

/**
 * 売上CSV取込 Mapper
 */
@Mapper
public interface DealMapper {

	
	/**
	 * 売上CSVデータを登録
	 * 
	 * @param inputlist 売上CSVデータ
	 * @return 登録件数
	 */
	int insertAll(@Param(value = "inputList") List<DealBean>inputList);


}