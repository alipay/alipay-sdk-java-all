package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.CareerOpenBasePrecisionLeadBatchDetailResult;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.career.precisionlead.jobtag.batchquery response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-17 15:08:05
 */
public class AlipayCommerceCareerPrecisionleadJobtagBatchqueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 1698481762484595516L;

	/** 
	 * 按批次号查询时返回批次操作类型。TAG 表示打标，UNTAG 表示去标。
	 */
	@ApiField("action_type")
	private String actionType;

	/** 
	 * null
	 */
	@ApiListField("batch_details")
	@ApiField("career_open_base_precision_lead_batch_detail_result")
	private List<CareerOpenBasePrecisionLeadBatchDetailResult> batchDetails;

	/** 
	 * 按批次号查询时返回的平台批次号。
	 */
	@ApiField("batch_no")
	private String batchNo;

	/** 
	 * 按批次号查询时返回精准线索岗位打标批次的处理状态。
	 */
	@ApiField("batch_status")
	private String batchStatus;

	/** 
	 * 按批次号查询时回显客户提交的批次号。
	 */
	@ApiField("out_batch_no")
	private String outBatchNo;

	public void setActionType(String actionType) {
		this.actionType = actionType;
	}
	public String getActionType( ) {
		return this.actionType;
	}

	public void setBatchDetails(List<CareerOpenBasePrecisionLeadBatchDetailResult> batchDetails) {
		this.batchDetails = batchDetails;
	}
	public List<CareerOpenBasePrecisionLeadBatchDetailResult> getBatchDetails( ) {
		return this.batchDetails;
	}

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

	public void setOutBatchNo(String outBatchNo) {
		this.outBatchNo = outBatchNo;
	}
	public String getOutBatchNo( ) {
		return this.outBatchNo;
	}

}
