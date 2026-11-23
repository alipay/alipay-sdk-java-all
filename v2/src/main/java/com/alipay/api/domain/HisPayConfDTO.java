package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 按服务商和医院维度返回的支付配置。
 *
 * @author auto create
 * @since 1.0, 2026-11-20 18:44:54
 */
public class HisPayConfDTO extends AlipayObject {

	private static final long serialVersionUID = 7514333174351856528L;

	/**
	 * 医院配置的支付方式：0-线下支付，1-线上支付，2-自费支付，3-支持线下和医保支付，4-支持线下和自费支付，5-支持医保和自费支付，6-支持线下、医保和自费支付，7-线上支付宝支付，8-线上医保支付，9-线上微信支付，10-医保支付。当前实现未命中配置时返回0。
	 */
	@ApiField("pay_way")
	private String payWay;

	public String getPayWay() {
		return this.payWay;
	}
	public void setPayWay(String payWay) {
		this.payWay = payWay;
	}

}
