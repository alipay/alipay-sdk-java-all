package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.aipay.agent.payment.verify response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-16 13:18:04
 */
public class AlipayAipayAgentPaymentVerifyResponse extends AlipayResponse {

	private static final long serialVersionUID = 4279337115292498915L;

	/** 
	 * 原 API 场景表示支付凭证是否有效。WEB 订单仅在本次校验并核销成功时返回 true；已核销返回 false。WAF 只有收到 true 才可放行本次访问，调用失败或超时不得放行，无需再调用履约接口。
	 */
	@ApiField("active")
	private Boolean active;

	/** 
	 * 订单金额，CNY
	 */
	@ApiField("amount")
	private String amount;

	/** 
	 * 外部幂等号
	 */
	@ApiField("out_trade_no")
	private String outTradeNo;

	/** 
	 * 原 API 场景按原规则返回的资源标识。WEB 订单不返回此字段，由服务端使用请求中的 resource_url 校验资源。
	 */
	@ApiField("resource_id")
	private String resourceId;

	/** 
	 * 本次校验的交易号，与支付结果返回的 trade_no 一致。
	 */
	@ApiField("trade_no")
	private String tradeNo;

	public void setActive(Boolean active) {
		this.active = active;
	}
	public Boolean getActive( ) {
		return this.active;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}
	public String getAmount( ) {
		return this.amount;
	}

	public void setOutTradeNo(String outTradeNo) {
		this.outTradeNo = outTradeNo;
	}
	public String getOutTradeNo( ) {
		return this.outTradeNo;
	}

	public void setResourceId(String resourceId) {
		this.resourceId = resourceId;
	}
	public String getResourceId( ) {
		return this.resourceId;
	}

	public void setTradeNo(String tradeNo) {
		this.tradeNo = tradeNo;
	}
	public String getTradeNo( ) {
		return this.tradeNo;
	}

}
