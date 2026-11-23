package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 卡密信息
 *
 * @author auto create
 * @since 1.0, 2026-11-16 20:42:23
 */
public class CardSecretDTO extends AlipayObject {

	private static final long serialVersionUID = 6297488791875224152L;

	/**
	 * 卡号信息
	 */
	@ApiField("virtual_card_no")
	private String virtualCardNo;

	/**
	 * 卡密码
	 */
	@ApiField("virtual_card_password")
	private String virtualCardPassword;

	public String getVirtualCardNo() {
		return this.virtualCardNo;
	}
	public void setVirtualCardNo(String virtualCardNo) {
		this.virtualCardNo = virtualCardNo;
	}

	public String getVirtualCardPassword() {
		return this.virtualCardPassword;
	}
	public void setVirtualCardPassword(String virtualCardPassword) {
		this.virtualCardPassword = virtualCardPassword;
	}

}
