package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.open.sp.skill.audit.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-20 13:42:55
 */
public class AlipayOpenSpSkillAuditQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 7566891547223787283L;

	/** 
	 * 审核结果：true-通过, false-未通过
	 */
	@ApiField("audit_result")
	private Boolean auditResult;

	/** 
	 * 驳回原因（审核驳回时透出）
	 */
	@ApiField("reject_reason")
	private String rejectReason;

	/** 
	 * 审核状态
	 */
	@ApiField("status")
	private String status;

	public void setAuditResult(Boolean auditResult) {
		this.auditResult = auditResult;
	}
	public Boolean getAuditResult( ) {
		return this.auditResult;
	}

	public void setRejectReason(String rejectReason) {
		this.rejectReason = rejectReason;
	}
	public String getRejectReason( ) {
		return this.rejectReason;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	public String getStatus( ) {
		return this.status;
	}

}
