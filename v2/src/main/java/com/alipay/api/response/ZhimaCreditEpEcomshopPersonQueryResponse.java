package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.domain.EcomStoreResult;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: zhima.credit.ep.ecomshop.person.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-12 15:07:56
 */
public class ZhimaCreditEpEcomshopPersonQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 5148339864723356614L;

	/** 
	 * 数据明细
	 */
	@ApiField("data")
	private EcomStoreResult data;

	/** 
	 * 查得标记：true / false
	 */
	@ApiField("data_found")
	private Boolean dataFound;

	public void setData(EcomStoreResult data) {
		this.data = data;
	}
	public EcomStoreResult getData( ) {
		return this.data;
	}

	public void setDataFound(Boolean dataFound) {
		this.dataFound = dataFound;
	}
	public Boolean getDataFound( ) {
		return this.dataFound;
	}

}
