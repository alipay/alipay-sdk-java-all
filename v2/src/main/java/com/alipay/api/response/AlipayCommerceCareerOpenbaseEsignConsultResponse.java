package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.career.openbase.esign.consult response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-11 09:48:01
 */
public class AlipayCommerceCareerOpenbaseEsignConsultResponse extends AlipayResponse {

	private static final long serialVersionUID = 7248538117921665342L;

	/** 
	 * 校验是否通过
	 */
	@ApiField("check_passed")
	private Boolean checkPassed;

	/** 
	 * 支付宝内部核销单据号
	 */
	@ApiField("order_no")
	private String orderNo;

	/** 
	 * 电子签服务商单据号
	 */
	@ApiField("out_biz_no")
	private String outBizNo;

	/** 
	 * 是否通过原因 SUCCESS：成功；SUBSCRIPTION_UNAVAILABLE：订阅不可用 ；FUND_INSUFFICIENT：余额不足
	 */
	@ApiField("reason_code")
	private String reasonCode;

	public void setCheckPassed(Boolean checkPassed) {
		this.checkPassed = checkPassed;
	}
	public Boolean getCheckPassed( ) {
		return this.checkPassed;
	}

	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}
	public String getOrderNo( ) {
		return this.orderNo;
	}

	public void setOutBizNo(String outBizNo) {
		this.outBizNo = outBizNo;
	}
	public String getOutBizNo( ) {
		return this.outBizNo;
	}

	public void setReasonCode(String reasonCode) {
		this.reasonCode = reasonCode;
	}
	public String getReasonCode( ) {
		return this.reasonCode;
	}

}
