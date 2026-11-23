package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 就诊卡创建
 *
 * @author auto create
 * @since 1.0, 2026-11-20 18:47:57
 */
public class AlipayCommerceMedicalRegisterMedicalcardCreateModel extends AlipayObject {

	private static final long serialVersionUID = 1651492913685134757L;

	/**
	 * 地区信息(JSON):{"province":"xxx","city":"xxx","district":"xxx","county":"xxx"}
	 */
	@ApiField("area")
	private String area;

	/**
	 * 出生日期
	 */
	@ApiField("birth_day")
	private String birthDay;

	/**
	 * 证件号码(优先从patientId查询填充,未传patientId时必填)
	 */
	@ApiField("card_no")
	private String cardNo;

	/**
	 * 患者证件类型编码，取自RegisterPatientCardTypeEnums；优先由patient_id对应就诊人信息填充，未传patient_id或就诊人信息缺失时按必填条件传入。
	 */
	@ApiField("card_type")
	private String cardType;

	/**
	 * 业务渠道编码，由调用方按挂号渠道接入配置传入；未配置时不传。
	 */
	@ApiField("channel")
	private String channel;

	/**
	 * 患者性别；优先从patient_id对应就诊人信息获取，不能获取时按必填条件传入。
	 */
	@ApiField("gender")
	private String gender;

	/**
	 * 服务商侧医院标识，从服务商医院基础数据或当前选中医院信息获取，非支付宝医院标准编码。
	 */
	@ApiField("hospital_id")
	private String hospitalId;

	/**
	 * 服务商编码，由服务商接入配置提供，用于定位对应的挂号服务商。
	 */
	@ApiField("isv_code")
	private String isvCode;

	/**
	 * 就诊卡卡号
	 */
	@ApiField("medical_card_no")
	private String medicalCardNo;

	/**
	 * 医保卡类型编码，取自MedicalCardTypeEnums。
	 */
	@ApiField("medical_card_type")
	private String medicalCardType;

	/**
	 * 支付宝用户在当前应用下的OpenID，由调用方通过支付宝用户授权获取；网关映射为内部user_id
	 */
	@ApiField("open_id")
	private String openId;

	/**
	 * 创建扩展(有条件传参,String JSON): {"fee_type":{"first_fee_type":"xxx","second_fee_type":"xxx"},"guardian_name":"xxx", "guardian_cert_type":"xxx","guardian_cert_no":"xxx","nationality":"xxx"}
	 */
	@ApiField("patient_create_prop")
	private String patientCreateProp;

	/**
	 * 域内就诊人标识，从已有就诊人查询或创建结果获取。
	 */
	@ApiField("patient_id")
	private String patientId;

	/**
	 * 用户姓名(优先从patientId查询填充,未传patientId时必填)
	 */
	@ApiField("patient_name")
	private String patientName;

	/**
	 * 患者手机号(优先从patientId查询填充,未传patientId时必填)
	 */
	@ApiField("phone")
	private String phone;

	/**
	 * 平台编码，由服务商接入配置提供，与服务商约定的挂号平台保持一致。
	 */
	@ApiField("platform_code")
	private String platformCode;

	/**
	 * 业务场景编码，由调用方按挂号场景接入配置传入；未配置时不传。
	 */
	@ApiField("scene_code")
	private String sceneCode;

	/**
	 * 支付宝用户UID；与open_id至少传一个，网关将open_id转换为user_id。
	 */
	@ApiField("user_id")
	private String userId;

	public String getArea() {
		return this.area;
	}
	public void setArea(String area) {
		this.area = area;
	}

	public String getBirthDay() {
		return this.birthDay;
	}
	public void setBirthDay(String birthDay) {
		this.birthDay = birthDay;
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

	public String getChannel() {
		return this.channel;
	}
	public void setChannel(String channel) {
		this.channel = channel;
	}

	public String getGender() {
		return this.gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getHospitalId() {
		return this.hospitalId;
	}
	public void setHospitalId(String hospitalId) {
		this.hospitalId = hospitalId;
	}

	public String getIsvCode() {
		return this.isvCode;
	}
	public void setIsvCode(String isvCode) {
		this.isvCode = isvCode;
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

	public String getOpenId() {
		return this.openId;
	}
	public void setOpenId(String openId) {
		this.openId = openId;
	}

	public String getPatientCreateProp() {
		return this.patientCreateProp;
	}
	public void setPatientCreateProp(String patientCreateProp) {
		this.patientCreateProp = patientCreateProp;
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

	public String getPhone() {
		return this.phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getPlatformCode() {
		return this.platformCode;
	}
	public void setPlatformCode(String platformCode) {
		this.platformCode = platformCode;
	}

	public String getSceneCode() {
		return this.sceneCode;
	}
	public void setSceneCode(String sceneCode) {
		this.sceneCode = sceneCode;
	}

	public String getUserId() {
		return this.userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}

}
