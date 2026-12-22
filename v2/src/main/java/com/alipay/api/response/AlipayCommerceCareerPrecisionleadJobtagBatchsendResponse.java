package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.career.precisionlead.jobtag.batchsend response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-17 15:23:07
 */
public class AlipayCommerceCareerPrecisionleadJobtagBatchsendResponse extends AlipayResponse {

	private static final long serialVersionUID = 6341159747899271376L;

	/** 
	 * 平台生成的批次号，用于查询批次处理结果。
	 */
	@ApiField("batch_no")
	private String batchNo;

	/** 
	 * 精准线索岗位打标批次处理状态。新批次受理成功时为 PENDING。
	 */
	@ApiField("batch_status")
	private String batchStatus;

	public void setBatchNo(String batchNo) {
		this.batchNo = batchNo;
	}
	public String getBatchNo( ) {
		return this.batchNo;
	}

	public void setBatchStatus(String batchStatus) {
		this.batchStatus = batchStatus;
	}
	public String getBatchStatus( ) {
		return this.batchStatus;
	}

}
