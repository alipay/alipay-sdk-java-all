package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.domain.CustomerCheckInfoDTO;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: anttech.oceanbase.obglobal.customercheck.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-02 17:53:04
 */
public class AnttechOceanbaseObglobalCustomercheckQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 6135966661293928567L;

	/** 
	 * 结果
	 */
	@ApiField("result")
	private CustomerCheckInfoDTO result;

	public void setResult(CustomerCheckInfoDTO result) {
		this.result = result;
	}
	public CustomerCheckInfoDTO getResult( ) {
		return this.result;
	}

}
