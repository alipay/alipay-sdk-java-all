package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 开放平台用户模型
 *
 * @author auto create
 * @since 1.0, 2026-11-06 16:55:34
 */
public class InsOpenUserDTO extends AlipayObject {

	private static final long serialVersionUID = 2459857711842323747L;

	/**
	 * 地址
	 */
	@ApiField("address")
	private String address;

	/**
	 * 银行名称
	 */
	@ApiField("bank_name")
	private String bankName;

	/**
	 * 证件名称
	 */
	@ApiField("id_card_name")
	private String idCardName;

	/**
	 * 证件号码
	 */
	@ApiField("id_card_no")
	private String idCardNo;

	/**
	 * 10身份证；22社会统一信用代码；55护照；23营业执照
	 */
	@ApiField("id_card_type")
	private Long idCardType;

	/**
	 * 用户id
	 */
	@ApiField("open_id")
	private String openId;

	/**
	 * 手机号
	 */
	@ApiField("phone")
	private String phone;

	/**
	 * 用户id
	 */
	@ApiField("user_id")
	private String userId;

	/**
	 * 用户名称
	 */
	@ApiField("user_name")
	private String userName;

	/**
	 * 用户类型
	 */
	@ApiField("user_type")
	private String userType;

	/**
	 * 收款账户类型
	 */
	@ApiField("withdraw_account_type")
	private String withdrawAccountType;

	public String getAddress() {
		return this.address;
	}
	public void setAddress(String address) {
		this.address = address;
	}

	public String getBankName() {
		return this.bankName;
	}
	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

	public String getIdCardName() {
		return this.idCardName;
	}
	public void setIdCardName(String idCardName) {
		this.idCardName = idCardName;
	}

	public String getIdCardNo() {
		return this.idCardNo;
	}
	public void setIdCardNo(String idCardNo) {
		this.idCardNo = idCardNo;
	}

	public Long getIdCardType() {
		return this.idCardType;
	}
	public void setIdCardType(Long idCardType) {
		this.idCardType = idCardType;
	}

	public String getOpenId() {
		return this.openId;
	}
	public void setOpenId(String openId) {
		this.openId = openId;
	}

	public String getPhone() {
		return this.phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getUserId() {
		return this.userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getUserName() {
		return this.userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getUserType() {
		return this.userType;
	}
	public void setUserType(String userType) {
		this.userType = userType;
	}

	public String getWithdrawAccountType() {
		return this.withdrawAccountType;
	}
	public void setWithdrawAccountType(String withdrawAccountType) {
		this.withdrawAccountType = withdrawAccountType;
	}

}
