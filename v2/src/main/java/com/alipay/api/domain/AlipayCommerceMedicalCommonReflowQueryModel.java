package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 三方回流数据查询返现记录
 *
 * @author auto create
 * @since 1.0, 2026-11-06 18:22:59
 */
public class AlipayCommerceMedicalCommonReflowQueryModel extends AlipayObject {

	private static final long serialVersionUID = 4697876816489553438L;

	/**
	 * 渠道
	 */
	@ApiField("channel")
	private String channel;

	/**
	 * 设备 mac_id
	 */
	@ApiField("mac_id")
	private String macId;

	/**
	 * 订单号
	 */
	@ApiField("order_id")
	private String orderId;

	public String getChannel() {
		return this.channel;
	}
	public void setChannel(String channel) {
		this.channel = channel;
	}

	public String getMacId() {
		return this.macId;
	}
	public void setMacId(String macId) {
		this.macId = macId;
	}

	public String getOrderId() {
		return this.orderId;
	}
	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

}
