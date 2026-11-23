package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * AI面试-回传人工面试结果与入职状态
 *
 * @author auto create
 * @since 1.0, 2026-11-16 13:02:56
 */
public class AlipayCommerceCareerJobinterviewNotifyModel extends AlipayObject {

	private static final long serialVersionUID = 4241887512831691145L;

	/**
	 * 对AI面试结果的人工复核说明。
	 */
	@ApiField("ai_interview_review_reason")
	private String aiInterviewReviewReason;

	/**
	 * PASS 通过，NOT_PASS 不通过，PENDING 待定。
	 */
	@ApiField("ai_interview_review_result")
	private String aiInterviewReviewResult;

	/**
	 * ONBOARDED：已入职；NOT_ONBOARDED：未入职。
	 */
	@ApiField("entry_status")
	private String entryStatus;

	/**
	 * 人工面试结果的补充说明。
	 */
	@ApiField("manual_interview_reason")
	private String manualInterviewReason;

	/**
	 * PASS 通过，NOT_PASS 不通过，PENDING 待定。
	 */
	@ApiField("manual_interview_result")
	private String manualInterviewResult;

	/**
	 * 平台面试订单号，由AI面试系统生成，与out_biz_no一对一关联。
	 */
	@ApiField("order_no")
	private String orderNo;

	/**
	 * 由商户系统提供，一场面试固定使用一个值。
	 */
	@ApiField("out_biz_no")
	private String outBizNo;

	public String getAiInterviewReviewReason() {
		return this.aiInterviewReviewReason;
	}
	public void setAiInterviewReviewReason(String aiInterviewReviewReason) {
		this.aiInterviewReviewReason = aiInterviewReviewReason;
	}

	public String getAiInterviewReviewResult() {
		return this.aiInterviewReviewResult;
	}
	public void setAiInterviewReviewResult(String aiInterviewReviewResult) {
		this.aiInterviewReviewResult = aiInterviewReviewResult;
	}

	public String getEntryStatus() {
		return this.entryStatus;
	}
	public void setEntryStatus(String entryStatus) {
		this.entryStatus = entryStatus;
	}

	public String getManualInterviewReason() {
		return this.manualInterviewReason;
	}
	public void setManualInterviewReason(String manualInterviewReason) {
		this.manualInterviewReason = manualInterviewReason;
	}

	public String getManualInterviewResult() {
		return this.manualInterviewResult;
	}
	public void setManualInterviewResult(String manualInterviewResult) {
		this.manualInterviewResult = manualInterviewResult;
	}

	public String getOrderNo() {
		return this.orderNo;
	}
	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}

	public String getOutBizNo() {
		return this.outBizNo;
	}
	public void setOutBizNo(String outBizNo) {
		this.outBizNo = outBizNo;
	}

}
