package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 芝麻守约人证匹配
 *
 * @author auto create
 * @since 1.0, 2026-10-29 21:08:00
 */
public class ZhimaCreditPeUsercertMatchModel extends AlipayObject {

	private static final long serialVersionUID = 3348642517429486271L;

	/**
	 * null
	 */
	@ApiListField("cert_no_list")
	@ApiField("string")
	private List<String> certNoList;

	/**
	 * 用户在商家小程序登录的手机号，后续预约使用同一号码
	 */
	@ApiField("mobile_no")
	private String mobileNo;

	public List<String> getCertNoList() {
		return this.certNoList;
	}
	public void setCertNoList(List<String> certNoList) {
		this.certNoList = certNoList;
	}

	public String getMobileNo() {
		return this.mobileNo;
	}
	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

}
