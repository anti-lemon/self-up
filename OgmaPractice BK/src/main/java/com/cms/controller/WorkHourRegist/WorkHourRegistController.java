package com.cms.controller.WorkHourRegist;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.cms.controller.base.ControllerBase;
import com.cms.form.WorkHourRegist.WorkHourRegistForm;
import com.cms.service.practice1.ReadDataBaseService;

/**
 * 勤怠CSV取込
 */
@Controller
@RequestMapping(value = "/WorkHourRegist/WorkHourRegist")
public class WorkHourRegistController extends ControllerBase {

	@Autowired
	ReadDataBaseService service;

	/**
	 * 練習画面の初期化処理
	 */
	@RequestMapping(method = RequestMethod.GET)
	public String init(Model model) {

		model.addAttribute("form", new WorkHourRegistForm());

		return "/WorkHourRegist/WorkHourRegist";
	}

	/**
	 * CSV取込
	 */
	@RequestMapping(params = "registCSVFile", method = RequestMethod.POST)
	public String registCSVFile(@ModelAttribute("form") @Valid WorkHourRegistForm form,BindingResult result, Model model) {
		String retMessage="";
		try {
			if(result.hasErrors()) {
				return "/WorkHourRegist/WorkHourRegist";
			}
			// CSVファイルを取込んで登録する
			//List<CmsEmployeeBean> ret = service.readDataFromMysql(form);
			//form.setResults(ret);

		} catch (Exception e) {
			System.out.println(e);
			//エラーメッセージを設定する
			form.setErrorMessage(e.getMessage());
		}


		model.addAttribute("form", form);
	    
		return "/WorkHourRegist/WorkHourRegist";
	}
}