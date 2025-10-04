package com.cms.controller.base;

import java.util.List;
import java.util.Map;

import javax.transaction.SystemException;

import org.springframework.beans.factory.annotation.Autowired;
//import org.apache.logging.log4j.LogManager;
//import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Component;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.cms.entity.shop.CmsShopBean;
import com.cms.form.shop.CmsShopForm;
import com.cms.form.shop.CmsShopListForm;
import com.cms.service.shopmodel.CmsSelectShopService;
import com.utils.ServiceUtils;

/**
 * 新規コントローラ
 */
@Component
public class ShopControllerBase {

	@Autowired
	CmsSelectShopService shopService;
	
	@Autowired
	ServiceUtils serviceUtils;

	/**
	 * メニューをクリックする
	 */
	@RequestMapping(value = "", params = "transitionTo", method = RequestMethod.POST)
	public String transitionTo(Model model, @RequestParam String transitionTo) {
		// 画面データ初期化
		return "redirect:" + transitionTo;
	}

	/**
	 * 共通項目設定(編集画面)
	 * 
	 * @param form    社員編集画面フォーム
	 * @param initFlg 画面初期化フラグ
	 * @throws SystemException 
	 */
	public void setCommonItem(CmsShopForm form, boolean initFlg) {

		try {
			
			// 選択リスト{EMPLOYEE_TYPE:社員種別}
			form.setShopTypeList(serviceUtils.getGeneralMastInfo("SHOP_TYPE"));
	
			if (initFlg) {
				
				form.setSelectedshopType("0");
				
			}
		
		} catch (SystemException se) {
			System.out.println(se.getMessage());
		}
	}

	/**
	 * 共通項目設定(一覧画面)
	 * 
	 * @param form    社員編集画面フォーム
	 * @param initFlg 初期化フラグ
	 * @throws SystemException 
	 */
	public void setCommonItem(CmsShopListForm form, boolean initFlg) throws SystemException  {

		// 選択リスト{EMPLOYEE_TYPE:社員種別}
		Map<String, String> genderMap = serviceUtils.getGeneralMastInfo("EMPLOYEE_KBN");
		genderMap.put("2", "すべて");
		form.setEmployeeKbnMap(genderMap);
		if (initFlg) {
			form.setSelectedEmployeeKbn("0");
		}

		Map<String, String> sexMap = serviceUtils.getGeneralMastInfo("SEXY");
		sexMap.put("2", "すべて");
		// 選択リスト{SEXY:性別}
		form.setSexyList(sexMap);
		if (initFlg) {
			form.setSelectedSexy("0");
		}

		// 選択リスト{JOB_TYPE:職種}
		form.setJobTypeList(serviceUtils.getGeneralMastInfo("JOB_TYPE"));
		if (initFlg) {
			form.setSelectedJobType("J5");
		}
	}

	// ----------PopUp画面（社員選択画面）・検索ボタン start----------

	@PostMapping(value = "/searchshops")
	@ResponseBody
	public List<CmsShopBean> searchshops(@RequestParam Map<String, Object> params) {

		CmsShopBean bean = new CmsShopBean();
		bean.setName(params.get("name").toString());
		List<CmsShopBean> result = shopService.select(bean);

		return result;
	}
	// ----------PopUp画面（社員選択画面）・検索ボタン end ----------
}