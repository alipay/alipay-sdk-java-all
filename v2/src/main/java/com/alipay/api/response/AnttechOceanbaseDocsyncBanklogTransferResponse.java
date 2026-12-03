package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: anttech.oceanbase.docsync.banklog.transfer response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-03 21:27:58
 */
public class AnttechOceanbaseDocsyncBanklogTransferResponse extends AlipayResponse {

	private static final long serialVersionUID = 7149873224485541548L;

	/** 
	 * 流水充值结果，true表示充值成功
	 */
	@ApiField("result")
	private Boolean result;

	public void setResult(Boolean result) {
		this.result = result;
	}
	public Boolean getResult( ) {
		return this.result;
	}

}
