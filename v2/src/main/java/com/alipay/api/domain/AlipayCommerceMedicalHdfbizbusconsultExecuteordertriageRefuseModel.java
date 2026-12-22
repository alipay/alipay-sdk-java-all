package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 执行单分诊拒绝
 *
 * @author auto create
 * @since 1.0, 2026-12-09 13:53:03
 */
public class AlipayCommerceMedicalHdfbizbusconsultExecuteordertriageRefuseModel extends AlipayObject {

	private static final long serialVersionUID = 8527521243824797527L;

	/**
	 * 意向id
	 */
	@ApiField("basic_intention_id")
	private String basicIntentionId;

	/**
	 * 描述
	 */
	@ApiField("comment")
	private String comment;

	/**
	 * 执行单id
	 */
	@ApiField("execute_order_id")
	private String executeOrderId;

	/**
	 * 审核员id
	 */
	@ApiField("inspector_id")
	private String inspectorId;

	/**
	 * 分诊拒绝原因
	 */
	@ApiField("reason")
	private String reason;

	public String getBasicIntentionId() {
		return this.basicIntentionId;
	}
	public void setBasicIntentionId(String basicIntentionId) {
		this.basicIntentionId = basicIntentionId;
	}

	public String getComment() {
		return this.comment;
	}
	public void setComment(String comment) {
		this.comment = comment;
	}

	public String getExecuteOrderId() {
		return this.executeOrderId;
	}
	public void setExecuteOrderId(String executeOrderId) {
		this.executeOrderId = executeOrderId;
	}

	public String getInspectorId() {
		return this.inspectorId;
	}
	public void setInspectorId(String inspectorId) {
		this.inspectorId = inspectorId;
	}

	public String getReason() {
		return this.reason;
	}
	public void setReason(String reason) {
		this.reason = reason;
	}

}
