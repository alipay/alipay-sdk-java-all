package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 交易前置查询接口
 *
 * @author auto create
 * @since 1.0, 2026-12-17 11:09:44
 */
public class AlipayTradePreQueryModel extends AlipayObject {

	private static final long serialVersionUID = 1783243769154261435L;

	/**
	 * 买家账号id
	 */
	@ApiField("buyer_id")
	private String buyerId;

	/**
	 * 支付宝用户的userId。
	 */
	@ApiField("buyer_open_id")
	private String buyerOpenId;

	/**
	 * 卖家登录id
	 */
	@ApiField("seller_login_id")
	private String sellerLoginId;

	public String getBuyerId() {
		return this.buyerId;
	}
	public void setBuyerId(String buyerId) {
		this.buyerId = buyerId;
	}

	public String getBuyerOpenId() {
		return this.buyerOpenId;
	}
	public void setBuyerOpenId(String buyerOpenId) {
		this.buyerOpenId = buyerOpenId;
	}

	public String getSellerLoginId() {
		return this.sellerLoginId;
	}
	public void setSellerLoginId(String sellerLoginId) {
		this.sellerLoginId = sellerLoginId;
	}

}
