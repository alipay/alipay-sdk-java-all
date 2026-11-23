package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 用户申请dpt的商户订单信息
 *
 * @author auto create
 * @since 1.0, 2026-11-17 19:41:25
 */
public class OrderParams extends AlipayObject {

	private static final long serialVersionUID = 6722529896233131495L;

	/**
	 * 外部订单号，用于幂等
	 */
	@ApiField("biz_order_no")
	private String bizOrderNo;

	/**
	 * 商户的pid
	 */
	@ApiField("merchant_pid")
	private String merchantPid;

	/**
	 * 订单金额，单位：元
	 */
	@ApiField("order_amount")
	private String orderAmount;

	public String getBizOrderNo() {
		return this.bizOrderNo;
	}
	public void setBizOrderNo(String bizOrderNo) {
		this.bizOrderNo = bizOrderNo;
	}

	public String getMerchantPid() {
		return this.merchantPid;
	}
	public void setMerchantPid(String merchantPid) {
		this.merchantPid = merchantPid;
	}

	public String getOrderAmount() {
		return this.orderAmount;
	}
	public void setOrderAmount(String orderAmount) {
		this.orderAmount = orderAmount;
	}

}
