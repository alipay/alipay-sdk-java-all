package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.trade.subscription.migrate response.
 * 
 * @author auto create
 * @since 1.0, 2026-10-29 15:42:56
 */
public class AlipayTradeSubscriptionMigrateResponse extends AlipayResponse {

	private static final long serialVersionUID = 6647383733163614291L;

	/** 
	 * 待迁移的协议号
	 */
	@ApiField("agreement_no")
	private String agreementNo;

	/** 
	 * 迁移状态，若校验通过则返回迁移中
	 */
	@ApiField("status")
	private String status;

	public void setAgreementNo(String agreementNo) {
		this.agreementNo = agreementNo;
	}
	public String getAgreementNo( ) {
		return this.agreementNo;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	public String getStatus( ) {
		return this.status;
	}

}
