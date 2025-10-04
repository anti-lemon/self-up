package com.cms.service.shopmodel;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cms.entity.shop.CmsShopBean;
import com.cms.mapper.shop.CmsShopMapper;

/**
 * 社員選択画面 Service
 */
@Service
public class CmsSelectShopServiceImpl implements CmsSelectShopService {

	/****** Mapper ******/
	@Autowired
	CmsShopMapper businessMapper;

	/**
	 * 社員選択画面_検索処理
	 * 
	 * @param bean 社員Bean
	 * @return 検索結果
	 */
	public List<CmsShopBean> select(CmsShopBean bean) {
		
		List<CmsShopBean> retList = businessMapper.select(bean);
		
		return retList;
	}

}