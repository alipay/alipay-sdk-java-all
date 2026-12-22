package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 转签进度节点（action=MODIFY_PROGRESS 时必传）
 *
 * @author auto create
 * @since 1.0, 2026-12-21 19:18:06
 */
public class HomedoctorModifyProgressInfoDTO extends AlipayObject {

	private static final long serialVersionUID = 5245926275447363275L;

	/**
	 * 转签后医生ID，签约后分配模式不传
	 */
	@ApiField("doctor_id")
	private String doctorId;

	/**
	 * 转签后医生姓名
	 */
	@ApiField("doctor_name")
	private String doctorName;

	/**
	 * 医生联系电话
	 */
	@ApiField("doctor_phone_number")
	private String doctorPhoneNumber;

	/**
	 * 机构纬度
	 */
	@ApiField("latitude")
	private String latitude;

	/**
	 * 机构经度
	 */
	@ApiField("longitude")
	private String longitude;

	/**
	 * 机构地址
	 */
	@ApiField("org_address")
	private String orgAddress;

	/**
	 * 转签后机构编码
	 */
	@ApiField("org_code")
	private String orgCode;

	/**
	 * 转签后机构名称
	 */
	@ApiField("org_name")
	private String orgName;

	/**
	 * 机构联系电话
	 */
	@ApiField("org_phone_number")
	private String orgPhoneNumber;

	/**
	 * 转签后签约周期，不传沿用原周期 当前字段已废弃(服务包可签约多个，请使用service_plat_list字段传入)
	 */
	@ApiField("period")
	@Deprecated
	private String period;

	/**
	 * 拒绝原因
	 */
	@ApiField("reject_reason")
	private String rejectReason;

	/**
	 * 转签后服务包ID，不传沿用原服务包 当前字段已废弃(服务包可签约多个，请使用service_plan_list字段传入)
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
	 * 转签后服务包名称 当前字段已废弃(服务包可签约多个，请使用service_plat_list字段传入)
	 */
	@ApiField("service_plan_name")
	@Deprecated
	private String servicePlanName;

	/**
	 * 转签后签约结束时间
	 */
	@ApiField("sign_end_date")
	private String signEndDate;

	/**
	 * 转签后签约开始时间
	 */
	@ApiField("sign_start_date")
	private String signStartDate;

	/**
	 * 转签后团队ID，签约后分配模式不传
	 */
	@ApiField("team_id")
	private String teamId;

	/**
	 * 转签后团队名称
	 */
	@ApiField("team_name")
	private String teamName;

	/**
	 * 团队联系电话
	 */
	@ApiField("team_phone_number")
	private String teamPhoneNumber;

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
