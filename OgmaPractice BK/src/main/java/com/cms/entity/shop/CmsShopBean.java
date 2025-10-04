package com.cms.entity.shop;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Data
@Table(name = "cms_shop")
public class CmsShopBean {
	@Id
	@Column(name = "shopId")
	private String shopId;
	
	@Column(name = "name")
	private String name;
	
	@Column(name = "startdate")
	private String startdate;
	
	@Column(name = "address")
	private String address;
	
	@Column(name = "phone")
	private String phone;
	
	@Column(name = "endDate")
	private String endDate;
	
	@Column(name = "shopType")
	private String shopType;
	
}
