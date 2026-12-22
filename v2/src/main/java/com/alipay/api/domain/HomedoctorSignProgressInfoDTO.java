package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 签约进度节点（action=SIGN_PROGRESS 时必传）
 *
 * @author auto create
 * @since 1.0, 2026-12-21 19:18:06
 */
public class HomedoctorSignProgressInfoDTO extends AlipayObject {

	private static final long serialVersionUID = 6628544336376249411L;

	/**
	 * 医生证件号
	 */
	@ApiField("doctor_cert_no")
	private String doctorCertNo;

	/**
	 * 分配医生ID
	 */
	@ApiField("doctor_id")
	private String doctorId;

	/**
	 * 分配医生姓名
	 */
	@ApiField("doctor_name")
	private String doctorName;

	/**
	 * 医生联系电话
	 */
	@ApiField("doctor_phone_number")
	private String doctorPhoneNumber;

	/**
	 * 服务包费用（单位分） 当前字段已废弃(服务包可签约多个，请传入service_plan_list字段)
	 */
	@ApiField("fee")
	@Deprecated
	private String fee;

	/**
	 * 机构纬度（GCJ-02）
	 */
	@ApiField("latitude")
	private String latitude;

	/**
	 * 机构经度（GCJ-02）
	 */
	@ApiField("longitude")
	private String longitude;

	/**
	 * 机构地址（待面访导航）
	 */
	@ApiField("org_address")
	private String orgAddress;

	/**
	 * 机构编码
	 */
	@ApiField("org_code")
	private String orgCode;

	/**
	 * 机构名称
	 */
	@ApiField("org_name")
	private String orgName;

	/**
	 * 机构联系电话
	 */
	@ApiField("org_phone_number")
	private String orgPhoneNumber;

	/**
	 * 支付金额（预留，单位分）
	 */
	@ApiField("pay_amount")
	private String payAmount;

	/**
	 * 支付时间（预留，本期不使用）
	 */
	@ApiField("pay_time")
	private String payTime;

	/**
	 * 签约周期 当前字段已废弃(服务包可签约多个，请传入service_plan_list字段)
	 */
	@ApiField("period")
	@Deprecated
	private String period;

	/**
	 * 拒绝原因（status=REJECTED 必传）
	 */
	@ApiField("reject_reason")
	private String rejectReason;

	/**
	 * 服务包ID 当前字段已废弃(服务包可签约多个，请传入service_plan_list字段)
	 */
	@ApiField("service_plan_id")
	@Deprecated
	private String servicePlanId;

	/**
	 * null
	 */
	@ApiListField("service_plan_list")
	@ApiField("homedoctor_service_plan_d_t_o")
	private List<HomedoctorServicePlanDTO> servicePlanList;

	/**
	 * 服务包名称 当前字段已废弃(服务包可签约多个，请传入service_plan_list字段)
	 */
	@ApiField("service_plan_name")
	@Deprecated
	private String servicePlanName;

	/**
	 * 签约结束时间
	 */
	@ApiField("sign_end_date")
	private String signEndDate;

	/**
	 * 签约开始时间
	 */
	@ApiField("sign_start_date")
	private String signStartDate;

	/**
	 * 团队ID
	 */
	@ApiField("team_id")
	private String teamId;

	/**
	 * 团队名称
	 */
	@ApiField("team_name")
	private String teamName;

	/**
	 * 团队联系电话
	 */
	@ApiField("team_phone_number")
	private String teamPhoneNumber;

	public String getDoctorCertNo() {
		return this.doctorCertNo;
	}
	public void setDoctorCertNo(String doctorCertNo) {
		this.doctorCertNo = doctorCertNo;
	}

	public String getDoctorId() {
		return this.doctorId;
	}
	public void setDoctorId(String doctorId) {
		this.doctorId = doctorId;
	}

	public String getDoctorName() {
		return this.doctorName;
	}
	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}

	public String getDoctorPhoneNumber() {
		return this.doctorPhoneNumber;
	}
	public void setDoctorPhoneNumber(String doctorPhoneNumber) {
		this.doctorPhoneNumber = doctorPhoneNumber;
	}

	public String getFee() {
		return this.fee;
	}
	public void setFee(String fee) {
		this.fee = fee;
	}

	public String getLatitude() {
		return this.latitude;
	}
	public void setLatitude(String latitude) {
		this.latitude = latitude;
	}

	public String getLongitude() {
		return this.longitude;
	}
	public void setLongitude(String longitude) {
		this.longitude = longitude;
	}

	public String getOrgAddress() {
		return this.orgAddress;
	}
	public void setOrgAddress(String orgAddress) {
		this.orgAddress = orgAddress;
	}

	public String getOrgCode() {
		return this.orgCode;
	}
	public void setOrgCode(String orgCode) {
		this.orgCode = orgCode;
	}

	public String getOrgName() {
		return this.orgName;
	}
	public void setOrgName(String orgName) {
		this.orgName = orgName;
	}

	public String getOrgPhoneNumber() {
		return this.orgPhoneNumber;
	}
	public void setOrgPhoneNumber(String orgPhoneNumber) {
		this.orgPhoneNumber = orgPhoneNumber;
	}

	public String getPayAmount() {
		return this.payAmount;
	}
	public void setPayAmount(String payAmount) {
		this.payAmount = payAmount;
	}

	public String getPayTime() {
		return this.payTime;
	}
	public void setPayTime(String payTime) {
		this.payTime = payTime;
	}

	public String getPeriod() {
		return this.period;
	}
	public void setPeriod(String period) {
		this.period = period;
	}

	public String getRejectReason() {
		return this.rejectReason;
	}
	public void setRejectReason(String rejectReason) {
		this.rejectReason = rejectReason;
	}

	public String getServicePlanId() {
		return this.servicePlanId;
	}
	public void setServicePlanId(String servicePlanId) {
		this.servicePlanId = servicePlanId;
	}

	public List<HomedoctorServicePlanDTO> getServicePlanList() {
		return this.servicePlanList;
	}
	public void setServicePlanList(List<HomedoctorServicePlanDTO> servicePlanList) {
		this.servicePlanList = servicePlanList;
	}

	public String getServicePlanName() {
		return this.servicePlanName;
	}
	public void setServicePlanName(String servicePlanName) {
		this.servicePlanName = servicePlanName;
	}

	public String getSignEndDate() {
		return this.signEndDate;
	}
	public void setSignEndDate(String signEndDate) {
		this.signEndDate = signEndDate;
	}

	public String getSignStartDate() {
		return this.signStartDate;
	}
	public void setSignStartDate(String signStartDate) {
		this.signStartDate = signStartDate;
	}

	public String getTeamId() {
		return this.teamId;
	}
	public void setTeamId(String teamId) {
		this.teamId = teamId;
	}

	public String getTeamName() {
		return this.teamName;
	}
	public void setTeamName(String teamName) {
		this.teamName = teamName;
	}

	public String getTeamPhoneNumber() {
		return this.teamPhoneNumber;
	}
	public void setTeamPhoneNumber(String teamPhoneNumber) {
		this.teamPhoneNumber = teamPhoneNumber;
	}

}
