package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.user.agreement.modify response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-11 16:53:03
 */
public class AlipayUserAgreementModifyResponse extends AlipayResponse {

	private static final long serialVersionUID = 4873391549187563554L;

	/** 
	 * 修改成功后返回的支付宝协议号。
	 */
	@ApiField("agreement_no")
	private String agreementNo;

	public void setAgreementNo(String agreementNo) {
		this.agreementNo = agreementNo;
	}
	public String getAgreementNo( ) {
		return this.agreementNo;
	}

}
