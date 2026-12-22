package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 智能满减发奖
 *
 * @author auto create
 * @since 1.0, 2026-12-14 11:28:06
 */
public class AlipayOfflineMarketingGapcateringThresholdTriggerModel extends AlipayObject {

	private static final long serialVersionUID = 6413313482773799666L;

	/**
	 * 用于标记支付宝用户在应用下的唯一标识。user_id 与 open_id 必须且只能传一个。
	 */
	@ApiField("open_id")
	private String openId;

	/**
	 * 发奖id,咨询接口时返回
	 */
	@ApiField("send_order_id")
	private String sendOrderId;

	/**
	 * 支付宝用户的userId。user_id 与 open_id 必须且只能传一个。
	 */
	@ApiField("user_id")
	private String userId;

	public String getOpenId() {
		return this.openId;
	}
	public void setOpenId(String openId) {
		this.openId = openId;
	}

	public String getSendOrderId() {
		return this.sendOrderId;
	}
	public void setSendOrderId(String sendOrderId) {
		this.sendOrderId = sendOrderId;
	}

	public String getUserId() {
		return this.userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}

}
