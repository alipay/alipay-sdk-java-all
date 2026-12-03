package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.retail.cashbackproduct.batchsend response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-06 17:02:59
 */
public class AlipayCommerceRetailCashbackproductBatchsendResponse extends AlipayResponse {

	private static final long serialVersionUID = 6183257223455254866L;

	/** 
	 * null
	 */
	@ApiListField("products")
	@ApiField("string")
	private List<String> products;

	public void setProducts(List<String> products) {
		this.products = products;
	}
	public List<String> getProducts( ) {
		return this.products;
	}

}
