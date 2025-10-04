package com.cms.service.Deal;

import com.cms.form.Deal.DealForm;

public interface DealService {

	

	/**
	 * 売買CSVを行う
	 * 
	 * @param form 売買CSV取込画面フォーム
	 * @return 正常登録メッセージ
	 * @throws Exception 
	 */
	public String registCsvfile(DealForm form) throws Exception;

	public int registCsvToMySql(String csvPath, int columnCount) throws Exception;

	
	
}
