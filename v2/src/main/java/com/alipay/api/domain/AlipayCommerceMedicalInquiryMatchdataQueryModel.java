package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 互联网医院匹配数据查询
 *
 * @author auto create
 * @since 1.0, 2026-12-10 19:18:07
 */
public class AlipayCommerceMedicalInquiryMatchdataQueryModel extends AlipayObject {

	private static final long serialVersionUID = 5658425519791188282L;

	/**
	 * 数据类型
	 */
	@ApiField("data_type")
	private String dataType;

	/**
	 * 医院编码
	 */
	@ApiField("hospital_id")
	private String hospitalId;

	/**
	 * 服务商编码
	 */
	@ApiField("isv_code")
	private String isvCode;

	/**
	 * null
	 */
	@ApiListField("original_id_list")
	@ApiField("string")
	private List<String> originalIdList;

	/**
	 * 平台编码
	 */
	@ApiField("platform_code")
	private String platformCode;

	public String getDataType() {
		return this.dataType;
	}
	public void setDataType(String dataType) {
		this.dataType = dataType;
	}

	public String getHospitalId() {
		return this.hospitalId;
	}
	public void setHospitalId(String hospitalId) {
		this.hospitalId = hospitalId;
	}

	public String getIsvCode() {
		return this.isvCode;
	}
	public void setIsvCode(String isvCode) {
		this.isvCode = isvCode;
	}

	public List<String> getOriginalIdList() {
		return this.originalIdList;
	}
	public void setOriginalIdList(List<String> originalIdList) {
		this.originalIdList = originalIdList;
	}

	public String getPlatformCode() {
		return this.platformCode;
	}
	public void setPlatformCode(String platformCode) {
		this.platformCode = platformCode;
	}

}
