package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.aipay.delegation.paytoken.cancel response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-17 19:41:24
 */
public class AlipayAipayDelegationPaytokenCancelResponse extends AlipayResponse {

	private static final long serialVersionUID = 6545663468571327654L;

	/** 
	 * 本次取消的委托支付凭证，与请求中的pay_token一致。
	 */
	@ApiField("pay_token")
	private String payToken;

	/** 
	 * 取消成功返回CANCEL（已取消），重复取消同样返回CANCEL。仅表示支付凭证已撤销，不表示交易关单或退款；已受理的在途支付仍可能完成。
	 */
	@ApiField("status")
	private String status;

	public void setPayToken(String payToken) {
		this.payToken = payToken;
	}
	public String getPayToken( ) {
		return this.payToken;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	public String getStatus( ) {
		return this.status;
	}

}
