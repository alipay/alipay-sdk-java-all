package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 精准线索-打标批次明细信息查询
 *
 * @author auto create
 * @since 1.0, 2026-12-17 15:08:05
 */
public class AlipayCommerceCareerPrecisionleadJobtagBatchqueryModel extends AlipayObject {

	private static final long serialVersionUID = 7896361217677726775L;

	/**
	 * 平台生成的批次号，用于查询批次处理结果。与 out_batch_no 二选一。
	 */
	@ApiField("batch_no")
	private String batchNo;

	/**
	 * 客户提交的外部批次号，用于查询批次处理结果。与 batch_no 二选一。
	 */
	@ApiField("out_batch_no")
	private String outBatchNo;

	/**
	 * 客户在岗位打标批次受理时提交的外部业务明细号。传入时仅返回所查询批次内该明细号对应的处理结果。
	 */
	@ApiField("out_biz_no")
	private String outBizNo;

	public String getBatchNo() {
		return this.batchNo;
	}
	public void setBatchNo(String batchNo) {
		this.batchNo = batchNo;
	}

	public String getOutBatchNo() {
		return this.outBatchNo;
	}
	public void setOutBatchNo(String outBatchNo) {
		this.outBatchNo = outBatchNo;
	}

	public String getOutBizNo() {
		return this.outBizNo;
	}
	public void setOutBizNo(String outBizNo) {
		this.outBizNo = outBizNo;
	}

}
