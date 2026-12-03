package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.RegisterMedicalCardVO;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.medical.register.medicalcard.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-02 10:01:26
 */
public class AlipayCommerceMedicalRegisterMedicalcardQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 8577259863886536446L;

	/** 
	 * null
	 */
	@ApiListField("medicalcards")
	@ApiField("register_medical_card_v_o")
	private List<RegisterMedicalCardVO> medicalcards;

	public void setMedicalcards(List<RegisterMedicalCardVO> medicalcards) {
		this.medicalcards = medicalcards;
	}
	public List<RegisterMedicalCardVO> getMedicalcards( ) {
		return this.medicalcards;
	}

}
