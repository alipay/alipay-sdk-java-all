package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.medical.register.payment.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-20 18:44:55
 */
public class AlipayCommerceMedicalRegisterPaymentQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 1342336566489732372L;

	/** 
	 * 挂号订单的支付业务状态，不表示本接口调用是否成功。FINISH：订单已支付；FAIL：订单支付未完成；WAIT：订单等待支付。接口调用错误通过平台标准错误码返回。
	 */
	@ApiField("pay_status")
	private String payStatus;

	/** 
	 * 支付时间(yyyy-MM-dd HH:mm:ss)
	 */
	@ApiField("pay_time")
	private String payTime;

	public void setPayStatus(String payStatus) {
		this.payStatus = payStatus;
	}
	public String getPayStatus( ) {
		return this.payStatus;
	}

	public void setPayTime(String payTime) {
		this.payTime = payTime;
	}
	public String getPayTime( ) {
		return this.payTime;
	}

}
