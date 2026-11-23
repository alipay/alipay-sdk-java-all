package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 转供缴费用户户号信息修改
 *
 * @author auto create
 * @since 1.0, 2026-11-11 16:14:15
 */
public class AlipayEbppEbppTransferTransferbillkeyModifyModel extends AlipayObject {

	private static final long serialVersionUID = 5791894573591535527L;

	/**
	 * 户号信息
	 */
	@ApiField("bill_key")
	private String billKey;

	/**
	 * 户号所属的出账机构
	 */
	@ApiField("inst_id")
	private String instId;

	/**
	 * 用于标记支付宝用户在应用下的唯一标识
	 */
	@ApiField("open_id")
	private String openId;

	/**
	 * 户名
	 */
	@ApiField("owner_name")
	private String ownerName;

	/**
	 * 户号二级键信息
	 */
	@ApiField("second_level_keys")
	private String secondLevelKeys;

	/**
	 * 三方地址
	 */
	@ApiField("third_party_address")
	private String thirdPartyAddress;

	/**
	 * 支付宝用户的userId。
	 */
	@ApiField("user_id")
	private String userId;

	public String getBillKey() {
		return this.billKey;
	}
	public void setBillKey(String billKey) {
		this.billKey = billKey;
	}

	public String getInstId() {
		return this.instId;
	}
	public void setInstId(String instId) {
		this.instId = instId;
	}

	public String getOpenId() {
		return this.openId;
	}
	public void setOpenId(String openId) {
		this.openId = openId;
	}

	public String getOwnerName() {
		return this.ownerName;
	}
	public void setOwnerName(String ownerName) {
		this.ownerName = ownerName;
	}

	public String getSecondLevelKeys() {
		return this.secondLevelKeys;
	}
	public void setSecondLevelKeys(String secondLevelKeys) {
		this.secondLevelKeys = secondLevelKeys;
	}

	public String getThirdPartyAddress() {
		return this.thirdPartyAddress;
	}
	public void setThirdPartyAddress(String thirdPartyAddress) {
		this.thirdPartyAddress = thirdPartyAddress;
	}

	public String getUserId() {
		return this.userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}

}
