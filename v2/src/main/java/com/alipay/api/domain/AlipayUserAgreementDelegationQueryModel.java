package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 支付宝个人代买委托任务查询接口
 *
 * @author auto create
 * @since 1.0, 2026-11-02 16:12:59
 */
public class AlipayUserAgreementDelegationQueryModel extends AlipayObject {

	private static final long serialVersionUID = 8636869642479496677L;

	/**
	 * AI付协议号
	 */
	@ApiField("agreement_no")
	private String agreementNo;

	/**
	 * 代买委托id
	 */
	@ApiField("delegation_id")
	private String delegationId;

	/**
	 * AI付外部签约号
	 */
	@ApiField("external_agreement_no")
	private String externalAgreementNo;

	/**
	 * 外部代买委托id
	 */
	@ApiField("external_delegation_id")
	private String externalDelegationId;

	/**
	 * 个人签约产品码，与“委托代买任务申请接口”的该值保持一致，商户可咨询技术支持。
	 */
	@ApiField("personal_product_code")
	private String personalProductCode;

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

	public String getExternalAgreementNo() {
		return this.externalAgreementNo;
	}
	public void setExternalAgreementNo(String externalAgreementNo) {
		this.externalAgreementNo = externalAgreementNo;
	}

	public String getExternalDelegationId() {
		return this.externalDelegationId;
	}
	public void setExternalDelegationId(String externalDelegationId) {
		this.externalDelegationId = externalDelegationId;
	}

	public String getPersonalProductCode() {
		return this.personalProductCode;
	}
	public void setPersonalProductCode(String personalProductCode) {
		this.personalProductCode = personalProductCode;
	}

}
