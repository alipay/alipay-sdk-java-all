package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.aipay.nowpay.commission.modify response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-18 14:54:58
 */
public class AlipayAipayNowpayCommissionModifyResponse extends AlipayResponse {

	private static final long serialVersionUID = 8192618131528523315L;

	/** 
	 * 商品是否开启抽佣状态
	 */
	@ApiField("commission_enabled")
	private Boolean commissionEnabled;

	/** 
	 * ENABLED：开启完成；DISABLED：关闭完成；SIGN_REQUIRED：须签约；SIGN_PENDING：签约审批中
	 */
	@ApiField("operation_status")
	private String operationStatus;

	/** 
	 * 未签约商家分账产品返回的支付宝签约页URL
	 */
	@ApiField("sign_page_url")
	private String signPageUrl;

	public void setCommissionEnabled(Boolean commissionEnabled) {
		this.commissionEnabled = commissionEnabled;
	}
	public Boolean getCommissionEnabled( ) {
		return this.commissionEnabled;
	}

	public void setOperationStatus(String operationStatus) {
		this.operationStatus = operationStatus;
	}
	public String getOperationStatus( ) {
		return this.operationStatus;
	}

	public void setSignPageUrl(String signPageUrl) {
		this.signPageUrl = signPageUrl;
	}
	public String getSignPageUrl( ) {
		return this.signPageUrl;
	}

}
