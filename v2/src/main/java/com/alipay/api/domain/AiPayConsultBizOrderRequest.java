package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-11-17 15:17:58
 */
public class AiPayConsultBizOrderRequest extends AlipayObject {

	private static final long serialVersionUID = 5197442588865381546L;

	/**
	 * 商户优惠后的订单金额，元为单位，两位小数
	 */
	@ApiField("amount")
	private String amount;

	/**
	 * 合作方标识
	 */
	@ApiField("partner_id")
	private String partnerId;

	/**
	 * 卖方标识
	 */
	@ApiField("seller_id")
	private String sellerId;

	public String getAmount() {
		return this.amount;
	}
	public void setAmount(String amount) {
		this.amount = amount;
	}

	public String getPartnerId() {
		return this.partnerId;
	}
	public void setPartnerId(String partnerId) {
		this.partnerId = partnerId;
	}

	public String getSellerId() {
		return this.sellerId;
	}
	public void setSellerId(String sellerId) {
		this.sellerId = sellerId;
	}

}
