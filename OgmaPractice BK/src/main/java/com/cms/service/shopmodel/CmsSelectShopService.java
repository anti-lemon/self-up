package com.cms.service.shopmodel;

import java.util.List;

import com.cms.entity.shop.CmsShopBean;
/**
 * 社員選択画面 Service
 */
public interface CmsSelectShopService {

	/**
	 * 社員選択画面_検索処理
	 * 
	 * @param bean 社員Bean
	 * @return List<CmsShopBean> 検索結果
	 */	
	public List<CmsShopBean> select(CmsShopBean bean);
	
}
