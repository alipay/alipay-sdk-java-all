package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.medical.register.medicalcard.create response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-20 18:47:57
 */
public class AlipayCommerceMedicalRegisterMedicalcardCreateResponse extends AlipayResponse {

	private static final long serialVersionUID = 4683952214734851943L;

	/** 
	 * 患者证件卡类型(String JSON)
	 */
	@ApiField("medical_card_prop")
	private String medicalCardProp;

	/** 
	 * 三方平台患者 ID（Service 返回值）
	 */
	@ApiField("patient_id")
	private String patientId;

	public void setMedicalCardProp(String medicalCardProp) {
		this.medicalCardProp = medicalCardProp;
	}
	public String getMedicalCardProp( ) {
		return this.medicalCardProp;
	}

	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}
	public String getPatientId( ) {
		return this.patientId;
	}

}
