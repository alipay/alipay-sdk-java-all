package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 精准线索-打标批次发送
 *
 * @author auto create
 * @since 1.0, 2026-12-17 15:23:07
 */
public class AlipayCommerceCareerPrecisionleadJobtagBatchsendModel extends AlipayObject {

	private static final long serialVersionUID = 4688761263686493145L;

	/**
	 * 批次的操作类型。TAG 表示打标，UNTAG 表示去标。
	 */
	@ApiField("action_type")
	private String actionType;

	/**
	 * null
	 */
	@ApiListField("batch_details")
	@ApiField("career_open_base_precision_lead_batch_detail")
	private List<CareerOpenBasePrecisionLeadBatchDetail> batchDetails;

	/**
	 * 客户提交的外部批次号，在调用应用内唯一，用于批次幂等。
	 */
	@ApiField("out_batch_no")
	private String outBatchNo;

	public String getActionType() {
		return this.actionType;
	}
	public void setActionType(String actionType) {
		this.actionType = actionType;
	}

	public List<CareerOpenBasePrecisionLeadBatchDetail> getBatchDetails() {
		return this.batchDetails;
	}
	public void setBatchDetails(List<CareerOpenBasePrecisionLeadBatchDetail> batchDetails) {
		this.batchDetails = batchDetails;
	}

	public String getOutBatchNo() {
		return this.outBatchNo;
	}
	public void setOutBatchNo(String outBatchNo) {
		this.outBatchNo = outBatchNo;
	}

}
