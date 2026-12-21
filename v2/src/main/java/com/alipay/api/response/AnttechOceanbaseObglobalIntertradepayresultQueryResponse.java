package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.domain.IntertradePaymentResultResponse;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: anttech.oceanbase.obglobal.intertradepayresult.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-10 20:18:03
 */
public class AnttechOceanbaseObglobalIntertradepayresultQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 8722935773759632278L;

	/** 
	 * 查询成功时返回的一条已结清原明细快照，包含明细金额、币种及关联发票。
	 */
	@ApiField("result")
	private IntertradePaymentResultResponse result;

	public void setResult(IntertradePaymentResultResponse result) {
		this.result = result;
	}
	public IntertradePaymentResultResponse getResult( ) {
		return this.result;
	}

}
