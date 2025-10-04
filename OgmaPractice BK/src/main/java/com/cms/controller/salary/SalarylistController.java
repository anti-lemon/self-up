package com.cms.controller.salary;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.cms.controller.base.ControllerBase;
import com.cms.entity.salary.SalaryBean;
import com.cms.form.salary.SalaryForm;
import com.cms.service.salary.SalaryListService;
import com.exception.BusinessException;

import io.micrometer.core.instrument.util.StringUtils;

/**
 * ログイン コントローラー
 */
@Controller
@RequestMapping(value = "/salary/Salarylist")
public class SalarylistController extends ControllerBase {

	@Autowired
	SalaryListService service;

	/**
	 * 練習画面の初期化処理
	 */
	@RequestMapping(method = RequestMethod.GET)
	public String init(Model model) {

		model.addAttribute("form", new SalaryForm());

		return "/salary/Salarylist";
	}
	/**
	 * データ検索
	 */
	@RequestMapping(params = "select", method = RequestMethod.POST)
	public String select(@ModelAttribute("form") SalaryForm form) {
		String retMessage="";
		try {
			// CSVファイルを取込んで登録する
			List<SalaryBean> ret = service.select(form);
			form.setResults(ret);

		} catch (BusinessException e) {
			System.out.println(e);
			//エラーメッセージを設定する
			retMessage=e.getMessage();
			if(StringUtils.isNotEmpty(retMessage)) {
			form.setErrorMessage(e.getMessage());
			}
			}

	    
		return "/salary/Salarylist";
	}
	
}