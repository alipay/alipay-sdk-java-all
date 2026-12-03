package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.retail.cashbackproduct.sync response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-06 16:56:06
 */
public class AlipayCommerceRetailCashbackproductSyncResponse extends AlipayResponse {

	private static final long serialVersionUID = 7476621714755195567L;

	/** 
	 * 分众返现活动根据product_type和product_id在分众服务侧生成的shan唯一主键
	 */
	@ApiField("id")
	private String id;

	public void setId(String id) {
		this.id = id;
	}
	public String getId( ) {
		return this.id;
	}

}
