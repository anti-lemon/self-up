package com.cms.entity.practice1;

import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

/**
 * 売買Bean
 */

@Data
@Table(name = "cms_employee")
public class Practice1bean extends Object {

	@Id
	@Column(name = "employeeid")
	private String salesId;

	@Column(name = "name")
	private Timestamp salesDay;

	@Column(name = "sex")
	private String storeId;

	@Column(name = "birthday")
	private String goodId;

	@Column(name = "address")
	private int salesCount;

	@Column(name = "phone")
	private Timestamp registDay;

	@Column(name = "joiningDate")
	private Timestamp updateDay;
	
	@Column(name = "mail")
	private int price;
	
	@Column(name = "addresss")
	private String addresss;
}
