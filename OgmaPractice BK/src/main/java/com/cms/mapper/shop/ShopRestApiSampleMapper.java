package com.cms.mapper.shop;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.cms.entity.shop.CmsShopBean;

/**
 * 社員情報 Mapper（RestApi）
 */
@Mapper
public interface ShopRestApiSampleMapper {
	
	/**
	 * 社員情報検索
	 * 
	 * @param bean 検索条件
	 */
	List<CmsShopBean> select(CmsShopBean bean);
	
	/**
	 * 社員情報保存
	 * 
	 * @param bean 登録項目
	 * @return CmsEmployeeBean 登録後の社員情報
	 */
	CmsShopBean save(CmsShopBean bean);
}