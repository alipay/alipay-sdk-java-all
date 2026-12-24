package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 描述优惠明细信息
 *
 * @author auto create
 * @since 1.0, 2026-12-21 10:55:07
 */
public class PromoParam extends AlipayObject {

	private static final long serialVersionUID = 8329691839433543832L;

	/**
	 * 存在延迟扣款这一类的场景，用这个时间表明用户发生交易的时间，比如说，在公交地铁场景，用户刷码出站的时间，和商户上送交易的时间是不一样的。
	 */
	@ApiField("actual_order_time")
	private String actualOrderTime;

	/**
	 * 用于营销标签识别与核销
	 */
	@ApiField("merchantpromo_tag")
	private String merchantpromoTag;

	public String getActualOrderTime() {
		return this.actualOrderTime;
	}
	public void setActualOrderTime(String actualOrderTime) {
		this.actualOrderTime = actualOrderTime;
	}

	public String getMerchantpromoTag() {
		return this.merchantpromoTag;
	}
	public void setMerchantpromoTag(String merchantpromoTag) {
		this.merchantpromoTag = merchantpromoTag;
	}

}
