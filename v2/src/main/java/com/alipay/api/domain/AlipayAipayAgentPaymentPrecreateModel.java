package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 按量付费预下单接口
 *
 * @author auto create
 * @since 1.0, 2026-12-16 13:18:04
 */
public class AlipayAipayAgentPaymentPrecreateModel extends AlipayObject {

	private static final long serialVersionUID = 3596331323925162858L;

	/**
	 * 接口付费金额，单位元，大于 0 且小于 50，最多 9 位小数，不支持科学计数法。未传 service_type 时必填；service_type=web 时不传，由支付宝按 URL 查询价格。
	 */
	@ApiField("amount")
	private String amount;

	/**
	 * 仅支持 CNY。service_type=web 时不传，由支付宝确定；原商户传价场景按原协议传入。
	 */
	@ApiField("currency")
	private String currency;

	/**
	 * 商品或服务名称。未传 service_type 时必填；service_type=web 时不传，由支付宝按 URL 查询。
	 */
	@ApiField("goods_name")
	private String goodsName;

	/**
	 * 交易备注，用于账单备注展示，可空
	 */
	@ApiField("memo")
	private String memo;

	/**
	 * 商户自身订单号，用于幂等控制，1～32 字符。WEB 场景由 WAF 为本次访问生成，同次预下单重试保持不变。
	 */
	@ApiField("out_trade_no")
	private String outTradeNo;

	/**
	 * 支付截止时间，带时区的 ISO 8601 格式。未传 service_type 时必填，超过后禁止支付；service_type=web 时不传，由支付宝确定。
	 */
	@ApiField("pay_before")
	private String payBefore;

	/**
	 * service_type=web 时必填，其他场景不传。WAF 实际访问的外部完整 HTTP(S) URL，不含账号密码或 #片段；保留原始路径、转义和查询参数，不传回源地址。
	 */
	@ApiField("resource_url")
	private String resourceUrl;

	/**
	 * 服务市场准入的服务标识。未传 service_type 时必填；service_type=web 时不传，由支付宝按 URL 查询。
	 */
	@ApiField("service_id")
	private String serviceId;

	/**
	 * 网页按量付费传 web；原商户传价场景不传。本期仅支持小写 web。
	 */
	@ApiField("service_type")
	private String serviceType;

	public String getAmount() {
		return this.amount;
	}
	public void setAmount(String amount) {
		this.amount = amount;
	}

	public String getCurrency() {
		return this.currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public String getGoodsName() {
		return this.goodsName;
	}
	public void setGoodsName(String goodsName) {
		this.goodsName = goodsName;
	}

	public String getMemo() {
		return this.memo;
	}
	public void setMemo(String memo) {
		this.memo = memo;
	}

	public String getOutTradeNo() {
		return this.outTradeNo;
	}
	public void setOutTradeNo(String outTradeNo) {
		this.outTradeNo = outTradeNo;
	}

	public String getPayBefore() {
		return this.payBefore;
	}
	public void setPayBefore(String payBefore) {
		this.payBefore = payBefore;
	}

	public String getResourceUrl() {
		return this.resourceUrl;
	}
	public void setResourceUrl(String resourceUrl) {
		this.resourceUrl = resourceUrl;
	}

	public String getServiceId() {
		return this.serviceId;
	}
	public void setServiceId(String serviceId) {
		this.serviceId = serviceId;
	}

	public String getServiceType() {
		return this.serviceType;
	}
	public void setServiceType(String serviceType) {
		this.serviceType = serviceType;
	}

}
