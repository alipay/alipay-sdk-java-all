package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 医患关系工作台IM页
 *
 * @author auto create
 * @since 1.0, 2026-12-14 09:58:06
 */
public class AlipayCommerceMedicalDoctorgwImfunctionQueryModel extends AlipayObject {

	private static final long serialVersionUID = 6467167262699639871L;

	/**
	 * 业务编码（按来源查场景时必填）
	 */
	@ApiField("business_code")
	private String businessCode;

	/**
	 * 渠道编码（按来源查场景时必填）
	 */
	@ApiField("channel_code")
	private String channelCode;

	/**
	 * 执行流程ID
	 */
	@ApiField("execution_flow_id")
	private String executionFlowId;

	/**
	 * 当前登录用户userId
	 */
	@ApiField("owner_id")
	private Long ownerId;

	/**
	 * 角色
	 */
	@ApiField("role")
	private String role;

	/**
	 * 来源：BaseFlow-{baseFlowId}
	 */
	@ApiField("source")
	private String source;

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

	public String getRole() {
		return this.role;
	}
	public void setRole(String role) {
		this.role = role;
	}

	public String getSource() {
		return this.source;
	}
	public void setSource(String source) {
		this.source = source;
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
