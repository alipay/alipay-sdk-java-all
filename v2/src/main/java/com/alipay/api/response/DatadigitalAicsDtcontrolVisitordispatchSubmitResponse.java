package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: datadigital.aics.dtcontrol.visitordispatch.submit response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-20 10:48:54
 */
public class DatadigitalAicsDtcontrolVisitordispatchSubmitResponse extends AlipayResponse {

	private static final long serialVersionUID = 7294279363359512137L;

	/** 
	 * 统一收单ID
	 */
	@ApiField("order_id")
	private String orderId;

	/** 
	 * 排队位置
	 */
	@ApiField("order_position")
	private String orderPosition;

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}
	public String getOrderId( ) {
		return this.orderId;
	}

	public void setOrderPosition(String orderPosition) {
		this.orderPosition = orderPosition;
	}
	public String getOrderPosition( ) {
		return this.orderPosition;
	}

}
