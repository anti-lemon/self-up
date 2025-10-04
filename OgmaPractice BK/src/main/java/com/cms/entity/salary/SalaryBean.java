package com.cms.entity.salary;

import javax.persistence.Table;

import lombok.Data;

@Data
@Table(name = "cms_employee")
public class SalaryBean {
	
	private String employeeId;
	private String name;
	private String salaryMonth;
	private String salary;
	private String workhours;
	private String disabledGeneration;
	private String cost;
	private String actualSalary;
	private String registDay;
	private String updateDay;
	
	
	
	
}

