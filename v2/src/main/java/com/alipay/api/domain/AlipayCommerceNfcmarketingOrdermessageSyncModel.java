package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 订单消息同步
 *
 * @author auto create
 * @since 1.0, 2026-11-07 19:46:54
 */
public class AlipayCommerceNfcmarketingOrdermessageSyncModel extends AlipayObject {

	private static final long serialVersionUID = 2685947422772961416L;

	/**
	 * 订单或退款状态原值
	 */
	@ApiField("event_status")
	private String eventStatus;

	/**
	 * 消息方向
	 */
	@ApiField("event_type")
	private String eventType;

	/**
	 * 消息ID
	 */
	@ApiField("message_id")
	private String messageId;

	/**
	 * 消息内容
	 */
	@ApiField("message_info")
	private String messageInfo;

	/**
	 * 正向订单ID
	 */
	@ApiField("order_no")
	private String orderNo;

	/**
	 * 分众唯一标识
	 */
	@ApiField("out_biz_no")
	private String outBizNo;

	/**
	 * 退款订单ID
	 */
	@ApiField("refund_order_no")
	private String refundOrderNo;

	/**
	 * 商品营销ID
	 */
	@ApiField("session_product_id")
	private String sessionProductId;

	/**
	 * 消息Topic
	 */
	@ApiField("topic")
	private String topic;

	public String getEventStatus() {
		return this.eventStatus;
	}
	public void setEventStatus(String eventStatus) {
		this.eventStatus = eventStatus;
	}

	public String getEventType() {
		return this.eventType;
	}
	public void setEventType(String eventType) {
		this.eventType = eventType;
	}

	public String getMessageId() {
		return this.messageId;
	}
	public void setMessageId(String messageId) {
		this.messageId = messageId;
	}

	public String getMessageInfo() {
		return this.messageInfo;
	}
	public void setMessageInfo(String messageInfo) {
		this.messageInfo = messageInfo;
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

	public String getRefundOrderNo() {
		return this.refundOrderNo;
	}
	public void setRefundOrderNo(String refundOrderNo) {
		this.refundOrderNo = refundOrderNo;
	}

	public String getSessionProductId() {
		return this.sessionProductId;
	}
	public void setSessionProductId(String sessionProductId) {
		this.sessionProductId = sessionProductId;
	}

	public String getTopic() {
		return this.topic;
	}
	public void setTopic(String topic) {
		this.topic = topic;
	}

}
