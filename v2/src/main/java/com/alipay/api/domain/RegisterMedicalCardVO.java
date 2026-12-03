package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-12-02 10:01:26
 */
public class RegisterMedicalCardVO extends AlipayObject {

	private static final long serialVersionUID = 5737566657787682317L;

	/**
	 * 已脱敏的患者证件号码。
	 */
	@ApiField("card_no")
	private String cardNo;

	/**
	 * 患者证件类型编码，取值沿用RegisterPlatformPatientInfoDTO.cardType（1至6），与创建就诊卡入参card_type使用的统一证件编码不同。
	 */
	@ApiField("card_type")
	private String cardType;

	/**
	 * 按就诊卡类型配置的卡面图标链接。
	 */
	@ApiField("icon_url")
	private String iconUrl;

	/**
	 * 原始就诊卡号，供挂号业务使用。
	 */
	@ApiField("medical_card_no")
	private String medicalCardNo;

	/**
	 * 就诊卡类型编码，按MedicalCardTypeEnums与服务商对接协议4.18约定返回。
	 */
	@ApiField("medical_card_type")
	private String medicalCardType;

	/**
	 * 三方平台患者标识。
	 */
	@ApiField("platform_patient_id")
	private String platformPatientId;

	public String getCardNo() {
		return this.cardNo;
	}
	public void setCardNo(String cardNo) {
		this.cardNo = cardNo;
	}

	public String getCardType() {
		return this.cardType;
	}
	public void setCardType(String cardType) {
		this.cardType = cardType;
	}

	public String getIconUrl() {
		return this.iconUrl;
	}
	public void setIconUrl(String iconUrl) {
		this.iconUrl = iconUrl;
	}

	public String getMedicalCardNo() {
		return this.medicalCardNo;
	}
	public void setMedicalCardNo(String medicalCardNo) {
		this.medicalCardNo = medicalCardNo;
	}

	public String getMedicalCardType() {
		return this.medicalCardType;
	}
	public void setMedicalCardType(String medicalCardType) {
		this.medicalCardType = medicalCardType;
	}

	public String getPlatformPatientId() {
		return this.platformPatientId;
	}
	public void setPlatformPatientId(String platformPatientId) {
		this.platformPatientId = platformPatientId;
	}

}
