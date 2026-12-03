package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 核身产品信息
 *
 * @author auto create
 * @since 1.0, 2026-11-17 10:06:26
 */
public class ValidateProductInfo extends AlipayObject {

	private static final long serialVersionUID = 8821678242637289994L;

	/**
	 * 人脸、法人人脸产品成功时必返，人脸比对分数；取值范围和精度以产品约定为准
	 */
	@ApiField("face_score")
	private Long faceScore;

	/**
	 * 法人人脸产品成功时必返
	 */
	@ApiField("legal_person_cert_no")
	private String legalPersonCertNo;

	/**
	 * 法人人脸产品成功时必返，法人证件类型；当前初始化仅接收法人身份证，因此为 ID_CARD
	 */
	@ApiField("legal_person_cert_type")
	private String legalPersonCertType;

	/**
	 * 法人人脸产品成功时必返，法人姓名
	 */
	@ApiField("legal_person_name")
	private String legalPersonName;

	/**
	 * 短信产品成功时必返，手机号脱敏
	 */
	@ApiField("mobile_no")
	private String mobileNo;

	/**
	 * 必返，核身成功的产品名称
	 */
	@ApiField("product_name")
	private String productName;

	/**
	 * 短信产品成功时必返，短信验证码，使用字符串保留前导零
	 */
	@ApiField("sms_code")
	private String smsCode;

	public Long getFaceScore() {
		return this.faceScore;
	}
	public void setFaceScore(Long faceScore) {
		this.faceScore = faceScore;
	}

	public String getLegalPersonCertNo() {
		return this.legalPersonCertNo;
	}
	public void setLegalPersonCertNo(String legalPersonCertNo) {
		this.legalPersonCertNo = legalPersonCertNo;
	}

	public String getLegalPersonCertType() {
		return this.legalPersonCertType;
	}
	public void setLegalPersonCertType(String legalPersonCertType) {
		this.legalPersonCertType = legalPersonCertType;
	}

	public String getLegalPersonName() {
		return this.legalPersonName;
	}
	public void setLegalPersonName(String legalPersonName) {
		this.legalPersonName = legalPersonName;
	}

	public String getMobileNo() {
		return this.mobileNo;
	}
	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getProductName() {
		return this.productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}

	public String getSmsCode() {
		return this.smsCode;
	}
	public void setSmsCode(String smsCode) {
		this.smsCode = smsCode;
	}

}
