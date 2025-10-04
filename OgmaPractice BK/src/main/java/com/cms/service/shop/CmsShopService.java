package com.cms.service.shop;

import com.cms.form.shop.CmsShopForm;
import com.cms.form.shop.CmsShopListForm;

public interface CmsShopService {

	/**
	 * 一覧画面
	 */	
	//一覧画面検索
	public CmsShopListForm select(CmsShopListForm form);
	//一覧画面【削除】
	public CmsShopListForm delete(CmsShopListForm form);
	public CmsShopListForm deleteAll(CmsShopListForm form);
	public CmsShopListForm optimismCheck(CmsShopListForm form);
	
	/**
	 * 新規画面
	 */
	//新規画面【データ保存】
	public CmsShopForm insert(CmsShopForm form);
	
	/**
	 * 更新画面
	 */	
	//更新画面【初期化】
	public CmsShopForm editInit(CmsShopForm form);
	//更新画面【データ保存】	
	public void update(CmsShopForm form);

	/**
	 * 参照画面
	 */	
	//参照画面【初期化】
	public CmsShopForm readInit(CmsShopForm form);
	
	


}
