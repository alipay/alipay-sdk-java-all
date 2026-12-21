package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 投标事件
 *
 * @author auto create
 * @since 1.0, 2026-12-11 10:38:05
 */
public class FxiaokeTenderEvent extends AlipayObject {

	private static final long serialVersionUID = 3639556457621278286L;

	/**
	 * null
	 */
	@ApiListField("attachments")
	@ApiField("fxiaoke_tender_attachment")
	private List<FxiaokeTenderAttachment> attachments;

	/**
	 * 新建事件须传，后续事件沿用原值
	 */
	@ApiField("created_at")
	private String createdAt;

	/**
	 * 截止日期
	 */
	@ApiField("deadline_date")
	private String deadlineDate;

	/**
	 * 事件标识
	 */
	@ApiField("event_id")
	private String eventId;

	/**
	 * 事件类型
	 */
	@ApiField("event_type")
	private String eventType;

	/**
	 * 是否有招标文件
	 */
	@ApiField("has_bid_document")
	private Boolean hasBidDocument;

	/**
	 * 海图商机编码
	 */
	@ApiField("lead_code")
	private String leadCode;

	/**
	 * 事件发生时间
	 */
	@ApiField("occurred_at")
	private String occurredAt;

	/**
	 * 来源租户
	 */
	@ApiField("source_tenant_id")
	private String sourceTenantId;

	/**
	 * 来源版本
	 */
	@ApiField("source_version")
	private Long sourceVersion;

	/**
	 * 投标任务标识
	 */
	@ApiField("task_id")
	private String taskId;

	/**
	 * 投标任务编号
	 */
	@ApiField("task_no")
	private String taskNo;

	public List<FxiaokeTenderAttachment> getAttachments() {
		return this.attachments;
	}
	public void setAttachments(List<FxiaokeTenderAttachment> attachments) {
		this.attachments = attachments;
	}

	public String getCreatedAt() {
		return this.createdAt;
	}
	public void setCreatedAt(String createdAt) {
		this.createdAt = createdAt;
	}

	public String getDeadlineDate() {
		return this.deadlineDate;
	}
	public void setDeadlineDate(String deadlineDate) {
		this.deadlineDate = deadlineDate;
	}

	public String getEventId() {
		return this.eventId;
	}
	public void setEventId(String eventId) {
		this.eventId = eventId;
	}

	public String getEventType() {
		return this.eventType;
	}
	public void setEventType(String eventType) {
		this.eventType = eventType;
	}

	public Boolean getHasBidDocument() {
		return this.hasBidDocument;
	}
	public void setHasBidDocument(Boolean hasBidDocument) {
		this.hasBidDocument = hasBidDocument;
	}

	public String getLeadCode() {
		return this.leadCode;
	}
	public void setLeadCode(String leadCode) {
		this.leadCode = leadCode;
	}

	public String getOccurredAt() {
		return this.occurredAt;
	}
	public void setOccurredAt(String occurredAt) {
		this.occurredAt = occurredAt;
	}

	public String getSourceTenantId() {
		return this.sourceTenantId;
	}
	public void setSourceTenantId(String sourceTenantId) {
		this.sourceTenantId = sourceTenantId;
	}

	public Long getSourceVersion() {
		return this.sourceVersion;
	}
	public void setSourceVersion(Long sourceVersion) {
		this.sourceVersion = sourceVersion;
	}

	public String getTaskId() {
		return this.taskId;
	}
	public void setTaskId(String taskId) {
		this.taskId = taskId;
	}

	public String getTaskNo() {
		return this.taskNo;
	}
	public void setTaskNo(String taskNo) {
		this.taskNo = taskNo;
	}

}
