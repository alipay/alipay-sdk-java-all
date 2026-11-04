package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.medical.inquiry.service.sync response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-02 14:57:30
 */
public class AlipayCommerceMedicalInquiryServiceSyncResponse extends AlipayResponse {

	private static final long serialVersionUID = 6375688926579983241L;

	/** 
	 * 同步记录id
	 */
	@ApiField("original_record_id")
	private String originalRecordId;

	public void setOriginalRecordId(String originalRecordId) {
		this.originalRecordId = originalRecordId;
	}
	public String getOriginalRecordId( ) {
		return this.originalRecordId;
	}

}
