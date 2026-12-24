package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 事件消息体
 *
 * @author auto create
 * @since 1.0, 2026-12-07 19:53:02
 */
public class AISaasReportEventPayload extends AlipayObject {

	private static final long serialVersionUID = 1887743178186781441L;

	/**
	 * 独立签约场景调用alipay.user.agreement.page.sign时传入的external_agreement_no
	 */
	@ApiField("external_agreement_no")
	private String externalAgreementNo;

	/**
	 * 外部交易号，调用标准收单接口传入的out_trade_no。如App支付的接口alipay.trade.app.pay、手机网站支付的接口alipay.trade.wap.pay、电脑网站支付的接口alipay.trade.page.pay，入参中的out_trade_no
	 */
	@ApiField("out_trade_no")
	private String outTradeNo;

	/**
	 * 商品ID
	 */
	@ApiField("product_id")
	private String productId;

	/**
	 * 商品名称
	 */
	@ApiField("product_name")
	private String productName;

	/**
	 * 订阅ID，调用alipay.trade.subscription.create返回的subscription_id
	 */
	@ApiField("subscription_id")
	private String subscriptionId;

	/**
	 * 如果支付流程通过第三方支付机构对接，可传第三方支付机构的单号
	 */
	@ApiField("third_party_inst_order_no")
	private String thirdPartyInstOrderNo;

	public String getExternalAgreementNo() {
		return this.externalAgreementNo;
	}
	public void setExternalAgreementNo(String externalAgreementNo) {
		this.externalAgreementNo = externalAgreementNo;
	}

	public String getOutTradeNo() {
		return this.outTradeNo;
	}
	public void setOutTradeNo(String outTradeNo) {
		this.outTradeNo = outTradeNo;
	}

	public String getProductId() {
		return this.productId;
	}
	public void setProductId(String productId) {
		this.productId = productId;
	}

	public String getProductName() {
		return this.productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}

	public String getSubscriptionId() {
		return this.subscriptionId;
	}
	public void setSubscriptionId(String subscriptionId) {
		this.subscriptionId = subscriptionId;
	}

	public String getThirdPartyInstOrderNo() {
		return this.thirdPartyInstOrderNo;
	}
	public void setThirdPartyInstOrderNo(String thirdPartyInstOrderNo) {
		this.thirdPartyInstOrderNo = thirdPartyInstOrderNo;
	}

}
