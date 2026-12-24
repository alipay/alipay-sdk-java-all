package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 阿福报到预绑定通过手机号获取阿福用户ID
 *
 * @author auto create
 * @since 1.0, 2026-12-23 16:47:58
 */
public class AlipayCommerceMedicalAfusigninHmuserQueryModel extends AlipayObject {

	private static final long serialVersionUID = 3144211982375353566L;

	/**
	 * 手机号
	 */
	@ApiField("mobile")
	private String mobile;

	public String getMobile() {
		return this.mobile;
	}
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

}
