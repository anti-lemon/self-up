package com.cms.entity.Deal;

import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

/**
 * 売買Bean
 */

@Data
@Table(name = "market_sales")
public class DealBean extends Object {

	@Id
	@Column(name = "salesId")
	private String salesId;

	@Column(name = "salesDay")
	private Timestamp salesDay;

	@Column(name = "storeId")
	private String storeId;

	@Column(name = "goodId")
	private String goodId;

	@Column(name = "salesCount")
	private int salesCount;

	@Column(name = "registDay")
	private Timestamp registDay;

	@Column(name = "updateDay")
	private Timestamp updateDay;
	
	@Column(name = "price")
	private int price;
	
	@Column(name = "addresss")
	private String addresss;
}
