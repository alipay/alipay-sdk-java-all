package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * A2A商户支付凭证验证
 *
 * @author auto create
 * @since 1.0, 2026-12-16 13:18:04
 */
public class AlipayAipayAgentPaymentVerifyModel extends AlipayObject {

	private static final long serialVersionUID = 4113133224281639669L;

	/**
	 * 买家客户端会话标识，用于校验买家身份。WEB 订单必填，由 WAF 原样透传客户端提供的 client_session，不解码或改写；原 API 场景保持原规则。
	 */
	@ApiField("client_session")
	private String clientSession;

	/**
	 * 支付凭证
	 */
	@ApiField("payment_proof")
	private String paymentProof;

	/**
	 * WEB 订单必填，原 API 场景不传。WAF 实际收到的外部完整 HTTP(S) URL，必须与预下单绑定的 URL 一致；不含账号密码或 #片段，保留路径、转义及查询参数，不传回源地址。
	 */
	@ApiField("resource_url")
	private String resourceUrl;

	/**
	 * 支付结果返回的交易号，与 payment_proof 属于同一订单，原样传入。不得使用 out_trade_no 或 amt_pre_pay_id 替代。
	 */
	@ApiField("trade_no")
	private String tradeNo;

	public String getClientSession() {
		return this.clientSession;
	}
	public void setClientSession(String clientSession) {
		this.clientSession = clientSession;
	}

	public String getPaymentProof() {
		return this.paymentProof;
	}
	public void setPaymentProof(String paymentProof) {
		this.paymentProof = paymentProof;
	}

	public String getResourceUrl() {
		return this.resourceUrl;
	}
	public void setResourceUrl(String resourceUrl) {
		this.resourceUrl = resourceUrl;
	}

	public String getTradeNo() {
		return this.tradeNo;
	}
	public void setTradeNo(String tradeNo) {
		this.tradeNo = tradeNo;
	}

}
