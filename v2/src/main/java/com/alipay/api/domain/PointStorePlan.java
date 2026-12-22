package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-12-11 13:58:01
 */
public class PointStorePlan extends AlipayObject {

	private static final long serialVersionUID = 3835697726646413283L;

	/**
	 * 当前授权交集内已确认商场数。
	 */
	@ApiField("approved_mall_count")
	private Long approvedMallCount;

	/**
	 * 活动结束时间，区间左闭右开。
	 */
	@ApiField("end_at")
	private Long endAt;

	/**
	 * 当前调用应用请求范围内的商场数。
	 */
	@ApiField("matched_mall_count")
	private Long matchedMallCount;

	/**
	 * 当前授权交集内待确认商场数。
	 */
	@ApiField("pending_mall_count")
	private Long pendingMallCount;

	/**
	 * IN_PROGRESS进行中、PAUSED暂停、ENDED结束；不代表商场已确认。
	 */
	@ApiField("plan_status")
	private String planStatus;

	/**
	 * 计划积分倍率。
	 */
	@ApiField("point_multiple")
	private String pointMultiple;

	/**
	 * 运营配置的积分类型。
	 */
	@ApiField("point_multiple_type")
	private String pointMultipleType;

	/**
	 * 积分有效期原始配置，不自行计算失效日。
	 */
	@ApiField("point_validity")
	private PointStorePointValidity pointValidity;

	/**
	 * 当前授权交集内已驳回商场数。
	 */
	@ApiField("rejected_mall_count")
	private Long rejectedMallCount;

	/**
	 * 多倍积分计划ID。
	 */
	@ApiField("scheme_id")
	private String schemeId;

	/**
	 * 运营配置的计划名称。
	 */
	@ApiField("scheme_name")
	private String schemeName;

	/**
	 * 活动开始时间，Asia/Shanghai毫秒时间戳。
	 */
	@ApiField("start_at")
	private Long startAt;

	/**
	 * 查询商场或门店时原样传入，运营重提后重新查询。
	 */
	@ApiField("submission_id")
	private String submissionId;

	public Long getApprovedMallCount() {
		return this.approvedMallCount;
	}
	public void setApprovedMallCount(Long approvedMallCount) {
		this.approvedMallCount = approvedMallCount;
	}

	public Long getEndAt() {
		return this.endAt;
	}
	public void setEndAt(Long endAt) {
		this.endAt = endAt;
	}

	public Long getMatchedMallCount() {
		return this.matchedMallCount;
	}
	public void setMatchedMallCount(Long matchedMallCount) {
		this.matchedMallCount = matchedMallCount;
	}

	public Long getPendingMallCount() {
		return this.pendingMallCount;
	}
	public void setPendingMallCount(Long pendingMallCount) {
		this.pendingMallCount = pendingMallCount;
	}

	public String getPlanStatus() {
		return this.planStatus;
	}
	public void setPlanStatus(String planStatus) {
		this.planStatus = planStatus;
	}

	public String getPointMultiple() {
		return this.pointMultiple;
	}
	public void setPointMultiple(String pointMultiple) {
		this.pointMultiple = pointMultiple;
	}

	public String getPointMultipleType() {
		return this.pointMultipleType;
	}
	public void setPointMultipleType(String pointMultipleType) {
		this.pointMultipleType = pointMultipleType;
	}

	public PointStorePointValidity getPointValidity() {
		return this.pointValidity;
	}
	public void setPointValidity(PointStorePointValidity pointValidity) {
		this.pointValidity = pointValidity;
	}

	public Long getRejectedMallCount() {
		return this.rejectedMallCount;
	}
	public void setRejectedMallCount(Long rejectedMallCount) {
		this.rejectedMallCount = rejectedMallCount;
	}

	public String getSchemeId() {
		return this.schemeId;
	}
	public void setSchemeId(String schemeId) {
		this.schemeId = schemeId;
	}

	public String getSchemeName() {
		return this.schemeName;
	}
	public void setSchemeName(String schemeName) {
		this.schemeName = schemeName;
	}

	public Long getStartAt() {
		return this.startAt;
	}
	public void setStartAt(Long startAt) {
		this.startAt = startAt;
	}

	public String getSubmissionId() {
		return this.submissionId;
	}
	public void setSubmissionId(String submissionId) {
		this.submissionId = submissionId;
	}

}
