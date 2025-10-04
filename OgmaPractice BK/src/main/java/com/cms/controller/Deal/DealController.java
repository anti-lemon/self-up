package com.cms.controller.Deal;

import javax.validation.Valid;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.cms.controller.base.ControllerBase;
import com.cms.form.Deal.DealForm;
import com.cms.service.Deal.DealService;

/**
 * 売買CSV取込
 */
@Controller
@RequestMapping(value = "/Deal/Deal")
public class DealController extends ControllerBase {

	@Autowired
	DealService service;

	/**
	 * 売買CSV取込の初期化処理
	 */
	@RequestMapping(method = RequestMethod.GET)
	public String init(Model model) {

		model.addAttribute("form", new DealForm());

		return "/Deal/Deal";
	}

	/**
	 * 売買CSV取込
	 */
	@RequestMapping(params = "registCSVFile", method = RequestMethod.POST)
	public String registCSVFile(@ModelAttribute("form") @Valid DealForm form,BindingResult result, Model model) {
		String retMessage="";
		String registCount="";
		try {
			if(result.hasErrors()) {
				return "/Deal/Deal";
			}
			registCount=service.registCsvfile(form);
			} 
		catch (Exception e) {
			System.out.println(e);
			
			//エラーメッセージを設定する
			retMessage=e.getMessage();
		}
			if(StringUtils.isNotEmpty(retMessage)) {
				form.setErrorMessage(retMessage);
			}else {
				form.setErrorMessage("CSVデータが登録されました。(登録件数："+registCount+")");
			}
			
		


		model.addAttribute("form", form);
	    
		return "/Deal/Deal";
	}
}