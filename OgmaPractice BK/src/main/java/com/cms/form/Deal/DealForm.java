package com.cms.form.Deal;

import javax.validation.constraints.NotEmpty;

import com.cms.form.BaseForm;

import lombok.Getter;
import lombok.Setter;

/**
 * CSV取込フォーム
 */
@Getter
@Setter
public class DealForm extends BaseForm{
	//CSVファイル
	@NotEmpty
	private String csvFile;
	//CSV項目数
	@NotEmpty
	private String columnCount;
	
	
	
}