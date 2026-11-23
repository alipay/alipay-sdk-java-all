package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.domain.CustomerIntertradeQueryResponse;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: anttech.oceanbase.obglobal.customerintertrade.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-02 10:43:00
 */
public class AnttechOceanbaseObglobalCustomerintertradeQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 7393493948769543715L;

	/** 
	 * 按官网账号及站点返回的单个客户对象，不是列表。无有效客户或业务失败时为空或不返回。只读取已落库的信息，不触发咨询、更新或通知。
	 */
	@ApiField("result")
	private CustomerIntertradeQueryResponse result;

	public void setResult(CustomerIntertradeQueryResponse result) {
		this.result = result;
	}
	public CustomerIntertradeQueryResponse getResult( ) {
		return this.result;
	}

}
