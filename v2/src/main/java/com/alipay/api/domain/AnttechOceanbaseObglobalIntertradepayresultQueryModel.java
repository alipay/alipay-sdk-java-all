package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 海图关交支付结算结果查询
 *
 * @author auto create
 * @since 1.0, 2026-12-10 20:18:03
 */
public class AnttechOceanbaseObglobalIntertradepayresultQueryModel extends AlipayObject {

	private static final long serialVersionUID = 1476629325827735292L;

	/**
	 * 支付成功通知中的明细事件键，64 位小写十六进制字符。同一条通知重试时沿用原值。
	 */
	@ApiField("event_key")
	private String eventKey;

	/**
	 * 原样传入通知中的事件类型，本期取 INTERTRADE_PAYMENT_SUCCEEDED。
	 */
	@ApiField("event_type")
	private String eventType;

	public String getEventKey() {
		return this.eventKey;
	}
	public void setEventKey(String eventKey) {
		this.eventKey = eventKey;
	}

	public String getEventType() {
		return this.eventType;
	}
	public void setEventType(String eventType) {
		this.eventType = eventType;
	}

}
