package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.open.sp.nfcexpoprod.content.check response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-21 09:58:01
 */
public class AlipayOpenSpNfcexpoprodContentCheckResponse extends AlipayResponse {

	private static final long serialVersionUID = 7223861371782442794L;

	/** 
	 * 送审时由平台生成，回查时回显
	 */
	@ApiField("audit_batch_id")
	private String auditBatchId;

	public void setAuditBatchId(String auditBatchId) {
		this.auditBatchId = auditBatchId;
	}
	public String getAuditBatchId( ) {
		return this.auditBatchId;
	}

}
