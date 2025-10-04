package com.cms.form.shop;

import java.util.List;
import java.util.Map;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Pattern;

import org.hibernate.validator.constraints.Length;

import com.cms.entity.shop.CmsShopBean;
import com.cms.form.BaseForm;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

/**
 * ユーザー情報 検索用リクエストデータ
 */
@Getter
@Setter
@Data
public class CmsShopForm extends BaseForm {

	/* 検索結果 */
	private List<CmsShopBean> results1;

	private String shopId;

	@NotEmpty
	@Length(max=8)
	private String name;
	private String type;

	//種別選択リスト
	@NotEmpty
	private String selectedshopType;
	private Map<String, String> shopTypeList;

	@NotEmpty
	@Length(max=50)
	private String address;
	
	//電話番号チェック
	@Pattern(regexp = "0\\d{1,3}\\d{1,4}\\d{4}", message = "電話番号の形式で入力してください(99999999999)")
	private String phone;

	@NotEmpty
	private String startDate;
	
	@NotEmpty
	private String endDate;
	
}