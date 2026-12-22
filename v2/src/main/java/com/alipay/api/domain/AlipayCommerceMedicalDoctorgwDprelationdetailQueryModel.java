package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 医患关系工作台
 *
 * @author auto create
 * @since 1.0, 2026-12-14 09:53:04
 */
public class AlipayCommerceMedicalDoctorgwDprelationdetailQueryModel extends AlipayObject {

	private static final long serialVersionUID = 8292367219524399737L;

	/**
	 * 医患关系id（baseFlowId）
	 */
	@ApiField("base_flow_id")
	private Long baseFlowId;

	/**
	 * 业务编码（按来源查场景时必填，如dprelation）
	 */
	@ApiField("business_code")
	private String businessCode;

	/**
	 * 渠道编码（按来源查场景时必填）
	 */
	@ApiField("channel_code")
	private String channelCode;

	/**
	 * 执行流程id
	 */
	@ApiField("execution_flow_id")
	private String executionFlowId;

	/**
	 * 当前登录用户userId（好大夫侧hdfUserId）
	 */
	@ApiField("owner_id")
	private Long ownerId;

	/**
	 * 患者病历夹ID
	 */
	@ApiField("patient_case_id")
	private Long patientCaseId;

	/**
	 * 角色
	 */
	@ApiField("role")
	private String role;

	/**
	 * 终端编码（按来源查场景时必填）
	 */
	@ApiField("terminal_code")
	private String terminalCode;

	/**
	 * 客户端版本号
	 */
	@ApiField("terminal_version")
	private String terminalVersion;

	public Long getBaseFlowId() {
		return this.baseFlowId;
	}
	public void setBaseFlowId(Long baseFlowId) {
		this.baseFlowId = baseFlowId;
	}

	public String getBusinessCode() {
		return this.businessCode;
	}
	public void setBusinessCode(String businessCode) {
		this.businessCode = businessCode;
	}

	public String getChannelCode() {
		return this.channelCode;
	}
	public void setChannelCode(String channelCode) {
		this.channelCode = channelCode;
	}

	public String getExecutionFlowId() {
		return this.executionFlowId;
	}
	public void setExecutionFlowId(String executionFlowId) {
		this.executionFlowId = executionFlowId;
	}

	public Long getOwnerId() {
		return this.ownerId;
	}
	public void setOwnerId(Long ownerId) {
		this.ownerId = ownerId;
	}

	public Long getPatientCaseId() {
		return this.patientCaseId;
	}
	public void setPatientCaseId(Long patientCaseId) {
		this.patientCaseId = patientCaseId;
	}

	public String getRole() {
		return this.role;
	}
	public void setRole(String role) {
		this.role = role;
	}

	public String getTerminalCode() {
		return this.terminalCode;
	}
	public void setTerminalCode(String terminalCode) {
		this.terminalCode = terminalCode;
	}

	public String getTerminalVersion() {
		return this.terminalVersion;
	}
	public void setTerminalVersion(String terminalVersion) {
		this.terminalVersion = terminalVersion;
	}

}
