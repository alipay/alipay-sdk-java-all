package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 筛选项
 *
 * @author auto create
 * @since 1.0, 2026-11-18 15:17:57
 */
public class RegisterFilterItem extends AlipayObject {

	private static final long serialVersionUID = 2878699848367418849L;

	/**
	 * null
	 */
	@ApiListField("district_code_list")
	@ApiField("string")
	private List<String> districtCodeList;

	/**
	 * null
	 */
	@ApiListField("hospital_level")
	@ApiField("string")
	private List<String> hospitalLevel;

	public List<String> getDistrictCodeList() {
		return this.districtCodeList;
	}
	public void setDistrictCodeList(List<String> districtCodeList) {
		this.districtCodeList = districtCodeList;
	}

	public List<String> getHospitalLevel() {
		return this.hospitalLevel;
	}
	public void setHospitalLevel(List<String> hospitalLevel) {
		this.hospitalLevel = hospitalLevel;
	}

}
