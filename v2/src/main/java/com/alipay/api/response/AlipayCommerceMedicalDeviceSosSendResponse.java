package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.medical.device.sos.send response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-09 15:32:59
 */
public class AlipayCommerceMedicalDeviceSosSendResponse extends AlipayResponse {

	private static final long serialVersionUID = 7174419955628411227L;

	/** 
	 * 平台生成的援助唯一标识
	 */
	@ApiField("assistance_id")
	private String assistanceId;

	/** 
	 * CONFIRMED：已确认；PENDING：待确认；REJECTED：已拒绝
	 */
	@ApiField("operation_result")
	private String operationResult;

	/** 
	 * 最新已确认的救援状态；尚未收到履约状态通知时可为空
	 */
	@ApiField("rescue_status")
	private String rescueStatus;

	public void setAssistanceId(String assistanceId) {
		this.assistanceId = assistanceId;
	}
	public String getAssistanceId( ) {
		return this.assistanceId;
	}

	public void setOperationResult(String operationResult) {
		this.operationResult = operationResult;
	}
	public String getOperationResult( ) {
		return this.operationResult;
	}

	public void setRescueStatus(String rescueStatus) {
		this.rescueStatus = rescueStatus;
	}
	public String getRescueStatus( ) {
		return this.rescueStatus;
	}

}
