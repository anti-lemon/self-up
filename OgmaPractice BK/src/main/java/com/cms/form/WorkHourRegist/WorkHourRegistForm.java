package com.cms.form.WorkHourRegist;

import javax.validation.constraints.NotEmpty;

import com.cms.form.BaseForm;

import lombok.Getter;
import lombok.Setter;

/**
 * CSV取込フォーム
 */
@Getter
@Setter
public class WorkHourRegistForm extends BaseForm{
	//CSVファイル
	@NotEmpty
	private String CSVFile;
	//CSV項目数
	@NotEmpty
	private String columnCount;
	
}