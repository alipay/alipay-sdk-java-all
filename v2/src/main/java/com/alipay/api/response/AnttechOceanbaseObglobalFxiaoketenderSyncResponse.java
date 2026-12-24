package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: anttech.oceanbase.obglobal.fxiaoketender.sync response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-11 10:38:05
 */
public class AnttechOceanbaseObglobalFxiaoketenderSyncResponse extends AlipayResponse {

	private static final long serialVersionUID = 7762545879345354266L;

	/** 
	 * 结果
	 */
	@ApiField("result")
	private String result;

	public void setResult(String result) {
		this.result = result;
	}
	public String getResult( ) {
		return this.result;
	}

}
