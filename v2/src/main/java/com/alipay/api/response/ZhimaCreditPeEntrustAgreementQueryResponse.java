package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.EntrustAgreement;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: zhima.credit.pe.entrust.agreement.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-14 21:08:01
 */
public class ZhimaCreditPeEntrustAgreementQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 4675952147272872369L;

	/** 
	 * null
	 */
	@ApiListField("agreement_list")
	@ApiField("entrust_agreement")
	private List<EntrustAgreement> agreementList;

	public void setAgreementList(List<EntrustAgreement> agreementList) {
		this.agreementList = agreementList;
	}
	public List<EntrustAgreement> getAgreementList( ) {
		return this.agreementList;
	}

}
