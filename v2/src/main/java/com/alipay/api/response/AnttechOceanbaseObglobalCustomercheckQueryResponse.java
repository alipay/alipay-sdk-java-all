package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.domain.CustomerCheckInfoDTO;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: anttech.oceanbase.obglobal.customercheck.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-17 22:03:00
 */
public class AnttechOceanbaseObglobalCustomercheckQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 4114735115893141723L;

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
