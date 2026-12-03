package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.fund.wallet.collectioncode.create response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-01 00:07:42
 */
public class AlipayFundWalletCollectioncodeCreateResponse extends AlipayResponse {

	private static final long serialVersionUID = 8713648633348543852L;

	/** 
	 * 获取的收款二维码跳转地址
	 */
	@ApiField("collection_code_url")
	private String collectionCodeUrl;

	public void setCollectionCodeUrl(String collectionCodeUrl) {
		this.collectionCodeUrl = collectionCodeUrl;
	}
	public String getCollectionCodeUrl( ) {
		return this.collectionCodeUrl;
	}

}
