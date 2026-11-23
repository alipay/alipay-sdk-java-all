package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 输出户号信息
 *
 * @author auto create
 * @since 1.0, 2026-11-12 10:43:43
 */
public class TransferBillkey extends AlipayObject {

	private static final long serialVersionUID = 1754968151746941698L;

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
	 * 二级户号键
	 */
	@ApiField("second_level_keys")
	private String secondLevelKeys;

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

	public String getSecondLevelKeys() {
		return this.secondLevelKeys;
	}
	public void setSecondLevelKeys(String secondLevelKeys) {
		this.secondLevelKeys = secondLevelKeys;
	}

}
