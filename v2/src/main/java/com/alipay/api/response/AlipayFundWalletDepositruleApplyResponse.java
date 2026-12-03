package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.fund.wallet.depositrule.apply response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-01 00:07:42
 */
public class AlipayFundWalletDepositruleApplyResponse extends AlipayResponse {

	private static final long serialVersionUID = 4221735375253598778L;

	/** 
	 * 申请凭证
	 */
	@ApiField("apply_token")
	private String applyToken;

	/** 
	 * 申请链接
	 */
	@ApiField("apply_url")
	private String applyUrl;

	public void setApplyToken(String applyToken) {
		this.applyToken = applyToken;
	}
	public String getApplyToken( ) {
		return this.applyToken;
	}

	public void setApplyUrl(String applyUrl) {
		this.applyUrl = applyUrl;
	}
	public String getApplyUrl( ) {
		return this.applyUrl;
	}

}
