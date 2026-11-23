package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-11-10 11:48:05
 */
public class TopUpVoucherInfo extends AlipayObject {

	private static final long serialVersionUID = 8587591871321783665L;

	/**
	 * 当前可用面额（元，去尾零）
	 */
	@ApiField("available_amount")
	private String availableAmount;

	/**
	 * 券过期时间，格式 yyyy-MM-dd HH:mm:ss
	 */
	@ApiField("gmt_expired")
	private String gmtExpired;

	/**
	 * 券名称
	 */
	@ApiField("name")
	private String name;

	/**
	 * 使用门槛（元，去尾零；无门槛为 0）
	 */
	@ApiField("threshold")
	private String threshold;

	/**
	 * 券id
	 */
	@ApiField("voucher_id")
	private String voucherId;

	public String getAvailableAmount() {
		return this.availableAmount;
	}
	public void setAvailableAmount(String availableAmount) {
		this.availableAmount = availableAmount;
	}

	public String getGmtExpired() {
		return this.gmtExpired;
	}
	public void setGmtExpired(String gmtExpired) {
		this.gmtExpired = gmtExpired;
	}

	public String getName() {
		return this.name;
	}
	public void setName(String name) {
		this.name = name;
	}

	public String getThreshold() {
		return this.threshold;
	}
	public void setThreshold(String threshold) {
		this.threshold = threshold;
	}

	public String getVoucherId() {
		return this.voucherId;
	}
	public void setVoucherId(String voucherId) {
		this.voucherId = voucherId;
	}

}
