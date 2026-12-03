package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 返现记录详情查询
 *
 * @author auto create
 * @since 1.0, 2026-11-29 10:32:56
 */
public class AlipayCommerceNfcmarketingCashbackQueryModel extends AlipayObject {

	private static final long serialVersionUID = 8514911336637628826L;

	/**
	 * 用户返现单全局业务编号
	 */
	@ApiField("cashback_id")
	private String cashbackId;

	/**
	 * 开放平台用户id
	 */
	@ApiField("open_id")
	private String openId;

	/**
	 * 订单来源
	 */
	@ApiField("order_business")
	private String orderBusiness;

	/**
	 * 订单id
	 */
	@ApiField("order_id")
	private String orderId;

	/**
	 * 支付宝用户id
	 */
	@ApiField("user_id")
	private String userId;

	public String getCashbackId() {
		return this.cashbackId;
	}
	public void setCashbackId(String cashbackId) {
		this.cashbackId = cashbackId;
	}

	public String getOpenId() {
		return this.openId;
	}
	public void setOpenId(String openId) {
		this.openId = openId;
	}

	public String getOrderBusiness() {
		return this.orderBusiness;
	}
	public void setOrderBusiness(String orderBusiness) {
		this.orderBusiness = orderBusiness;
	}

	public String getOrderId() {
		return this.orderId;
	}
	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public String getUserId() {
		return this.userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}

}
