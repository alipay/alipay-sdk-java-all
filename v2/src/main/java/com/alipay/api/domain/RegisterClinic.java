package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-11-18 15:15:01
 */
public class RegisterClinic extends AlipayObject {

	private static final long serialVersionUID = 1174963545755753979L;

	/**
	 * null
	 */
	@ApiListField("number_list")
	@ApiField("register_number")
	private List<RegisterNumber> numberList;

	/**
	 * 预约时间 yyyy-MM-dd
	 */
	@ApiField("register_date")
	private String registerDate;

	/**
	 * null
	 */
	@ApiListField("register_id_list")
	@ApiField("string")
	private List<String> registerIdList;

	/**
	 * 周几, 周一
	 */
	@ApiField("weekday")
	private String weekday;

	public List<RegisterNumber> getNumberList() {
		return this.numberList;
	}
	public void setNumberList(List<RegisterNumber> numberList) {
		this.numberList = numberList;
	}

	public String getRegisterDate() {
		return this.registerDate;
	}
	public void setRegisterDate(String registerDate) {
		this.registerDate = registerDate;
	}

	public List<String> getRegisterIdList() {
		return this.registerIdList;
	}
	public void setRegisterIdList(List<String> registerIdList) {
		this.registerIdList = registerIdList;
	}

	public String getWeekday() {
		return this.weekday;
	}
	public void setWeekday(String weekday) {
		this.weekday = weekday;
	}

}
