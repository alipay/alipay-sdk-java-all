package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 阿福互医创建问诊单
 *
 * @author auto create
 * @since 1.0, 2026-11-20 22:42:54
 */
public class AlipayCommerceMedicalIsvInquiryorderCreateModel extends AlipayObject {

	private static final long serialVersionUID = 2268516542945697662L;

	/**
	 * 订单金额
0元默认传0.00
单位：元
	 */
	@ApiField("amount")
	private String amount;

	/**
	 * aq就诊人id
	 */
	@ApiField("aq_patient_id")
	private String aqPatientId;

	/**
	 * 业务类型
报到：BAODAO_GIVE_TIMES
	 */
	@ApiField("business_type")
	private String businessType;

	/**
	 * 头疼
	 */
	@ApiField("disease_desc")
	private String diseaseDesc;

	/**
	 * 图文问诊：IMAGE_INQUIRY
	 */
	@ApiField("inquiry_mode")
	private String inquiryMode;

	/**
	 * 复诊：
FURTHER_CONSULTATION
	 */
	@ApiField("inquiry_type")
	private String inquiryType;

	/**
	 * ISV编码
	 */
	@ApiField("isv_code")
	private String isvCode;

	/**
	 * 报到送次数默认
IN_INQUIRY
	 */
	@ApiField("order_status")
	private String orderStatus;

	/**
	 * 医患关系会话id
报到送次数场景必传
	 */
	@ApiField("out_chat_id")
	private String outChatId;

	/**
	 * 三方医生id
	 */
	@ApiField("out_doctor_id")
	private String outDoctorId;

	/**
	 * 幂等key
out_order_id
	 */
	@ApiField("out_order_id")
	private String outOrderId;

	/**
	 * 2000-01-11
	 */
	@ApiField("patient_birthday")
	private String patientBirthday;

	/**
	 * 就诊人性别 男：MALE
	 */
	@ApiField("patient_gender")
	private String patientGender;

	/**
	 * 就诊人姓名
	 */
	@ApiField("patient_name")
	private String patientName;

	/**
	 * 平台编码
	 */
	@ApiField("platform_code")
	private String platformCode;

	/**
	 * 商品id
	 */
	@ApiField("service_id")
	private String serviceId;

	/**
	 * 阿福userId
	 */
	@ApiField("user_id")
	private String userId;

	public String getAmount() {
		return this.amount;
	}
	public void setAmount(String amount) {
		this.amount = amount;
	}

	public String getAqPatientId() {
		return this.aqPatientId;
	}
	public void setAqPatientId(String aqPatientId) {
		this.aqPatientId = aqPatientId;
	}

	public String getBusinessType() {
		return this.businessType;
	}
	public void setBusinessType(String businessType) {
		this.businessType = businessType;
	}

	public String getDiseaseDesc() {
		return this.diseaseDesc;
	}
	public void setDiseaseDesc(String diseaseDesc) {
		this.diseaseDesc = diseaseDesc;
	}

	public String getInquiryMode() {
		return this.inquiryMode;
	}
	public void setInquiryMode(String inquiryMode) {
		this.inquiryMode = inquiryMode;
	}

	public String getInquiryType() {
		return this.inquiryType;
	}
	public void setInquiryType(String inquiryType) {
		this.inquiryType = inquiryType;
	}

	public String getIsvCode() {
		return this.isvCode;
	}
	public void setIsvCode(String isvCode) {
		this.isvCode = isvCode;
	}

	public String getOrderStatus() {
		return this.orderStatus;
	}
	public void setOrderStatus(String orderStatus) {
		this.orderStatus = orderStatus;
	}

	public String getOutChatId() {
		return this.outChatId;
	}
	public void setOutChatId(String outChatId) {
		this.outChatId = outChatId;
	}

	public String getOutDoctorId() {
		return this.outDoctorId;
	}
	public void setOutDoctorId(String outDoctorId) {
		this.outDoctorId = outDoctorId;
	}

	public String getOutOrderId() {
		return this.outOrderId;
	}
	public void setOutOrderId(String outOrderId) {
		this.outOrderId = outOrderId;
	}

	public String getPatientBirthday() {
		return this.patientBirthday;
	}
	public void setPatientBirthday(String patientBirthday) {
		this.patientBirthday = patientBirthday;
	}

	public String getPatientGender() {
		return this.patientGender;
	}
	public void setPatientGender(String patientGender) {
		this.patientGender = patientGender;
	}

	public String getPatientName() {
		return this.patientName;
	}
	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}

	public String getPlatformCode() {
		return this.platformCode;
	}
	public void setPlatformCode(String platformCode) {
		this.platformCode = platformCode;
	}

	public String getServiceId() {
		return this.serviceId;
	}
	public void setServiceId(String serviceId) {
		this.serviceId = serviceId;
	}

	public String getUserId() {
		return this.userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}

}
