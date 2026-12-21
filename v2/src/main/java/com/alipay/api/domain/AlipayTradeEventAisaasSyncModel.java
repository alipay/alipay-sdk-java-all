package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 支付事件上报
 *
 * @author auto create
 * @since 1.0, 2026-12-07 19:53:02
 */
public class AlipayTradeEventAisaasSyncModel extends AlipayObject {

	private static final long serialVersionUID = 8475446582146481612L;

	/**
	 * 事件ID
	 */
	@ApiField("event_id")
	private String eventId;

	/**
	 * 事件消息体
	 */
	@ApiField("event_payload")
	private AISaasReportEventPayload eventPayload;

	/**
	 * 上报的事件类型
	 */
	@ApiField("event_type")
	private String eventType;

	/**
	 * 事件实际发生时间，yyyy-MM-dd HH:mm:ss。
	 */
	@ApiField("occurred_at")
	private String occurredAt;

	public String getEventId() {
		return this.eventId;
	}
	public void setEventId(String eventId) {
		this.eventId = eventId;
	}

	public AISaasReportEventPayload getEventPayload() {
		return this.eventPayload;
	}
	public void setEventPayload(AISaasReportEventPayload eventPayload) {
		this.eventPayload = eventPayload;
	}

	public String getEventType() {
		return this.eventType;
	}
	public void setEventType(String eventType) {
		this.eventType = eventType;
	}

	public String getOccurredAt() {
		return this.occurredAt;
	}
	public void setOccurredAt(String occurredAt) {
		this.occurredAt = occurredAt;
	}

}
