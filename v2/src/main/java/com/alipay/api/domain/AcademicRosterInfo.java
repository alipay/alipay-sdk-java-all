package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-12-04 18:23:00
 */
public class AcademicRosterInfo extends AlipayObject {

	private static final long serialVersionUID = 7525693598895847175L;

	/**
	 * 学工号
	 */
	@ApiField("roster_employee_no")
	private String rosterEmployeeNo;

	/**
	 * 名字
	 */
	@ApiField("roster_name")
	private String rosterName;

	public String getRosterEmployeeNo() {
		return this.rosterEmployeeNo;
	}
	public void setRosterEmployeeNo(String rosterEmployeeNo) {
		this.rosterEmployeeNo = rosterEmployeeNo;
	}

	public String getRosterName() {
		return this.rosterName;
	}
	public void setRosterName(String rosterName) {
		this.rosterName = rosterName;
	}

}
