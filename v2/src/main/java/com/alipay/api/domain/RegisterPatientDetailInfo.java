package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 就诊人信息
 *
 * @author auto create
 * @since 1.0, 2026-11-20 18:44:51
 */
public class RegisterPatientDetailInfo extends AlipayObject {

	private static final long serialVersionUID = 6196559619187384837L;

	/**
	 * 年龄单位；取值以平台枚举属性中列出的代码为准。
	 */
	@ApiField("age_unit")
	private String ageUnit;

	/**
	 * 出生日期
	 */
	@ApiField("birth_date")
	private String birthDate;

	/**
	 * 证件号
	 */
	@ApiField("card_no")
	private String cardNo;

	/**
	 * 就诊人证件类型展示名称；代码按证件类型返回中文说明（CertTypeEnum.memo），用于展示，不是患者证件类型数字编码。
	 */
	@ApiField("card_type")
	private String cardType;

	/**
	 * 城市
	 */
	@ApiField("city")
	private String city;

	/**
	 * 详细地址
	 */
	@ApiField("detail_address")
	private String detailAddress;

	/**
	 * 是否完善信息
	 */
	@ApiField("has_complete")
	private Boolean hasComplete;

	/**
	 * 就诊人年龄
	 */
	@ApiField("patient_age")
	private String patientAge;

	/**
	 * 就诊人证件状态，枚举值 0：未认证 1：已认证
	 */
	@ApiField("patient_cert_status")
	private String patientCertStatus;

	/**
	 * 就诊人性别；取值以平台枚举属性中列出的代码为准。
	 */
	@ApiField("patient_gender")
	private String patientGender;

	/**
	 * 性别描述
	 */
	@ApiField("patient_gender_desc")
	private String patientGenderDesc;

	/**
	 * 就诊人id
	 */
	@ApiField("patient_id")
	private String patientId;

	/**
	 * 就诊人姓名
	 */
	@ApiField("patient_name")
	private String patientName;

	/**
	 * 就诊人与支付宝用户关系的展示名称，按代码关系枚举返回中文。协议中的myself等英文是内部关系编码，并非当前展示名称。
	 */
	@ApiField("patient_relation")
	private String patientRelation;

	/**
	 * 手机号
	 */
	@ApiField("phone")
	private String phone;

	/**
	 * 省份
	 */
	@ApiField("province")
	private String province;

	/**
	 * 区县
	 */
	@ApiField("region")
	private String region;

	public String getAgeUnit() {
		return this.ageUnit;
	}
	public void setAgeUnit(String ageUnit) {
		this.ageUnit = ageUnit;
	}

	public String getBirthDate() {
		return this.birthDate;
	}
	public void setBirthDate(String birthDate) {
		this.birthDate = birthDate;
	}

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

	public String getCity() {
		return this.city;
	}
	public void setCity(String city) {
		this.city = city;
	}

	public String getDetailAddress() {
		return this.detailAddress;
	}
	public void setDetailAddress(String detailAddress) {
		this.detailAddress = detailAddress;
	}

	public Boolean getHasComplete() {
		return this.hasComplete;
	}
	public void setHasComplete(Boolean hasComplete) {
		this.hasComplete = hasComplete;
	}

	public String getPatientAge() {
		return this.patientAge;
	}
	public void setPatientAge(String patientAge) {
		this.patientAge = patientAge;
	}

	public String getPatientCertStatus() {
		return this.patientCertStatus;
	}
	public void setPatientCertStatus(String patientCertStatus) {
		this.patientCertStatus = patientCertStatus;
	}

	public String getPatientGender() {
		return this.patientGender;
	}
	public void setPatientGender(String patientGender) {
		this.patientGender = patientGender;
	}

	public String getPatientGenderDesc() {
		return this.patientGenderDesc;
	}
	public void setPatientGenderDesc(String patientGenderDesc) {
		this.patientGenderDesc = patientGenderDesc;
	}

	public String getPatientId() {
		return this.patientId;
	}
	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}

	public String getPatientName() {
		return this.patientName;
	}
	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}

	public String getPatientRelation() {
		return this.patientRelation;
	}
	public void setPatientRelation(String patientRelation) {
		this.patientRelation = patientRelation;
	}

	public String getPhone() {
		return this.phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getProvince() {
		return this.province;
	}
	public void setProvince(String province) {
		this.province = province;
	}

	public String getRegion() {
		return this.region;
	}
	public void setRegion(String region) {
		this.region = region;
	}

}
