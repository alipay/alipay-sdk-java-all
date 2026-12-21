package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 智能满减发奖咨询
 *
 * @author auto create
 * @since 1.0, 2026-12-14 11:28:06
 */
public class AlipayOfflineMarketingGapcateringThresholdConsultModel extends AlipayObject {

	private static final long serialVersionUID = 3266815416894616162L;

	/**
	 * 用于标记支付宝用户在应用下的唯一标识。user_id 与 open_id 必须且只能传一个。
	 */
	@ApiField("open_id")
	private String openId;

	/**
	 * 用户消费时对应的门店id
	 */
	@ApiField("shop_id")
	private String shopId;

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

	public String getShopId() {
		return this.shopId;
	}
	public void setShopId(String shopId) {
		this.shopId = shopId;
	}

	public String getUserId() {
		return this.userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}

}
