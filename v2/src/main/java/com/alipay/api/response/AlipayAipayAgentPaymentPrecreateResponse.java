package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.aipay.agent.payment.precreate response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-16 13:18:04
 */
public class AlipayAipayAgentPaymentPrecreateResponse extends AlipayResponse {

	private static final long serialVersionUID = 1598729765897953766L;

	/** 
	 * service_type=web 时返回。当前成功预下单固定为 PAYMENT_REQUIRED，表示需要完成支付。
	 */
	@ApiField("access_status")
	private String accessStatus;

	/** 
	 * service_type=web 时返回，本次报价，单位元，0.01～49.99，保留两位小数。
	 */
	@ApiField("amount")
	private String amount;

	/** 
	 * 按量付费预下单编号，用于后续支付。WEB 场景原样写入 402 响应的 amtPaymentLink。
	 */
	@ApiField("amt_pre_pay_id")
	private String amtPrePayId;

	/** 
	 * service_type=web 时返回，固定 CNY。
	 */
	@ApiField("currency")
	private String currency;

	/** 
	 * service_type=web 时返回，支付宝查询得到的商品名称。
	 */
	@ApiField("goods_name")
	private String goodsName;

	/** 
	 * service_type=web 时返回，AI 付安装命令，WAF 原样透传给访问方。
	 */
	@ApiField("onboarding")
	private String onboarding;

	/** 
	 * service_type=web 时返回，本次预下单的商户订单号。
	 */
	@ApiField("out_trade_no")
	private String outTradeNo;

	/** 
	 * 成功预下单返回的实际支付截止时间，UTC ISO 8601 格式。
	 */
	@ApiField("pay_before")
	private String payBefore;

	/** 
	 * 支付二维码链接，与 amt_pre_pay_id 对应同一笔预下单。已生成支付入口时返回，WEB 场景同样支持；未生成时不返回。
	 */
	@ApiField("qr_code_url")
	private String qrCodeUrl;

	/** 
	 * service_type=web 时返回，订单绑定的完整资源 URL。
	 */
	@ApiField("resource_url")
	private String resourceUrl;

	public void setAccessStatus(String accessStatus) {
		this.accessStatus = accessStatus;
	}
	public String getAccessStatus( ) {
		return this.accessStatus;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}
	public String getAmount( ) {
		return this.amount;
	}

	public void setAmtPrePayId(String amtPrePayId) {
		this.amtPrePayId = amtPrePayId;
	}
	public String getAmtPrePayId( ) {
		return this.amtPrePayId;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public String getCurrency( ) {
		return this.currency;
	}

	public void setGoodsName(String goodsName) {
		this.goodsName = goodsName;
	}
	public String getGoodsName( ) {
		return this.goodsName;
	}

	public void setOnboarding(String onboarding) {
		this.onboarding = onboarding;
	}
	public String getOnboarding( ) {
		return this.onboarding;
	}

	public void setOutTradeNo(String outTradeNo) {
		this.outTradeNo = outTradeNo;
	}
	public String getOutTradeNo( ) {
		return this.outTradeNo;
	}

	public void setPayBefore(String payBefore) {
		this.payBefore = payBefore;
	}
	public String getPayBefore( ) {
		return this.payBefore;
	}

	public void setQrCodeUrl(String qrCodeUrl) {
		this.qrCodeUrl = qrCodeUrl;
	}
	public String getQrCodeUrl( ) {
		return this.qrCodeUrl;
	}

	public void setResourceUrl(String resourceUrl) {
		this.resourceUrl = resourceUrl;
	}
	public String getResourceUrl( ) {
		return this.resourceUrl;
	}

}
