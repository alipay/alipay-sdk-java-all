package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-11-19 11:28:03
 */
public class DoctorAgentInfo extends AlipayObject {

	private static final long serialVersionUID = 2638255166413538156L;

	/**
	 * 智能体id
	 */
	@ApiField("agent_id")
	private String agentId;

	/**
	 * 智能体图标
	 */
	@ApiField("agent_img")
	private String agentImg;

	/**
	 * 智能体链接
	 */
	@ApiField("agent_url")
	private String agentUrl;

	/**
	 * arec智能体id
	 */
	@ApiField("arec_agent_id")
	private String arecAgentId;

	/**
	 * 头像id
	 */
	@ApiField("avatar_id")
	private String avatarId;

	/**
	 * 科室名
	 */
	@ApiField("department_name")
	private String departmentName;

	/**
	 * 医生id
	 */
	@ApiField("doctor_id")
	private String doctorId;

	/**
	 * 医生名
	 */
	@ApiField("doctor_name")
	private String doctorName;

	/**
	 * 是否开通智能体，包括阿福智能体和科普智能体
	 */
	@ApiField("enabled")
	private Boolean enabled;

	/**
	 * 是否已启用主页
	 */
	@ApiField("enabled_home")
	private Boolean enabledHome;

	/**
	 * 医院认证
	 */
	@ApiField("hospital_accreditation")
	private String hospitalAccreditation;

	/**
	 * 医院名
	 */
	@ApiField("hospital_name")
	private String hospitalName;

	/**
	 * 是否是科普智能体
	 */
	@ApiField("popular_assistant_flag")
	private Boolean popularAssistantFlag;

	/**
	 * 配置id
	 */
	@ApiField("released_config_id")
	private String releasedConfigId;

	/**
	 * 医生职称
	 */
	@ApiField("title")
	private String title;

	public String getAgentId() {
		return this.agentId;
	}
	public void setAgentId(String agentId) {
		this.agentId = agentId;
	}

	public String getAgentImg() {
		return this.agentImg;
	}
	public void setAgentImg(String agentImg) {
		this.agentImg = agentImg;
	}

	public String getAgentUrl() {
		return this.agentUrl;
	}
	public void setAgentUrl(String agentUrl) {
		this.agentUrl = agentUrl;
	}

	public String getArecAgentId() {
		return this.arecAgentId;
	}
	public void setArecAgentId(String arecAgentId) {
		this.arecAgentId = arecAgentId;
	}

	public String getAvatarId() {
		return this.avatarId;
	}
	public void setAvatarId(String avatarId) {
		this.avatarId = avatarId;
	}

	public String getDepartmentName() {
		return this.departmentName;
	}
	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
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

	public Boolean getEnabled() {
		return this.enabled;
	}
	public void setEnabled(Boolean enabled) {
		this.enabled = enabled;
	}

	public Boolean getEnabledHome() {
		return this.enabledHome;
	}
	public void setEnabledHome(Boolean enabledHome) {
		this.enabledHome = enabledHome;
	}

	public String getHospitalAccreditation() {
		return this.hospitalAccreditation;
	}
	public void setHospitalAccreditation(String hospitalAccreditation) {
		this.hospitalAccreditation = hospitalAccreditation;
	}

	public String getHospitalName() {
		return this.hospitalName;
	}
	public void setHospitalName(String hospitalName) {
		this.hospitalName = hospitalName;
	}

	public Boolean getPopularAssistantFlag() {
		return this.popularAssistantFlag;
	}
	public void setPopularAssistantFlag(Boolean popularAssistantFlag) {
		this.popularAssistantFlag = popularAssistantFlag;
	}

	public String getReleasedConfigId() {
		return this.releasedConfigId;
	}
	public void setReleasedConfigId(String releasedConfigId) {
		this.releasedConfigId = releasedConfigId;
	}

	public String getTitle() {
		return this.title;
	}
	public void setTitle(String title) {
		this.title = title;
	}

}
