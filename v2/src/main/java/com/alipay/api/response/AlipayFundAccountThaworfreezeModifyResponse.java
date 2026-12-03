package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.fund.account.thaworfreeze.modify response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-01 00:07:36
 */
public class AlipayFundAccountThaworfreezeModifyResponse extends AlipayResponse {

	private static final long serialVersionUID = 7255896682361714944L;

	/** 
	 * 淘宝uid
	 */
	@ApiField("taobao_user_id")
	private String taobaoUserId;

	public void setTaobaoUserId(String taobaoUserId) {
		this.taobaoUserId = taobaoUserId;
	}
	public String getTaobaoUserId( ) {
		return this.taobaoUserId;
	}

}
