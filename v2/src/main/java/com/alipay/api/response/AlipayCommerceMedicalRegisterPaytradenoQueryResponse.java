package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.medical.register.paytradeno.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-20 18:44:53
 */
public class AlipayCommerceMedicalRegisterPaytradenoQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 7698963982233266641L;

	/** 
	 * 外部订单id
	 */
	@ApiField("out_order_id")
	private String outOrderId;

	/** 
	 * 扩展出参
	 */
	@ApiField("pay_prop")
	private String payProp;

	/** 
	 * 交易号
	 */
	@ApiField("trade_no")
	private String tradeNo;

	public void setOutOrderId(String outOrderId) {
		this.outOrderId = outOrderId;
	}
	public String getOutOrderId( ) {
		return this.outOrderId;
	}

	public void setPayProp(String payProp) {
		this.payProp = payProp;
	}
	public String getPayProp( ) {
		return this.payProp;
	}

	public void setTradeNo(String tradeNo) {
		this.tradeNo = tradeNo;
	}
	public String getTradeNo( ) {
		return this.tradeNo;
	}

}
