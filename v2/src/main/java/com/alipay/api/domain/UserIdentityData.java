package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 用户身份
 *
 * @author auto create
 * @since 1.0, 2026-11-17 15:17:58
 */
public class UserIdentityData extends AlipayObject {

	private static final long serialVersionUID = 7274136329845799621L;

	/**
	 * AI付协议号
	 */
	@ApiField("agreement_no")
	private String agreementNo;

	/**
	 * 委托任务id
	 */
	@ApiField("delegation_id")
	private String delegationId;

	public String getAgreementNo() {
		return this.agreementNo;
	}
	public void setAgreementNo(String agreementNo) {
		this.agreementNo = agreementNo;
	}

	public String getDelegationId() {
		return this.delegationId;
	}
	public void setDelegationId(String delegationId) {
		this.delegationId = delegationId;
	}

}
