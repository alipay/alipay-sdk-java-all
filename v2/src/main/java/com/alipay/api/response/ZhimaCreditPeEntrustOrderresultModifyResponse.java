package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: zhima.credit.pe.entrust.orderresult.modify response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-27 13:18:02
 */
public class ZhimaCreditPeEntrustOrderresultModifyResponse extends AlipayResponse {

	private static final long serialVersionUID = 5869413153229447286L;

	/** 
	 * 本次受理的 ZMCB 单号。
	 */
	@ApiField("credit_biz_order_id")
	private String creditBizOrderId;

	/** 
	 * 本次成功受理的回传类型。重试已受理的历史上报时，返回该次上报的类型。
	 */
	@ApiField("result_type")
	private String resultType;

	public void setCreditBizOrderId(String creditBizOrderId) {
		this.creditBizOrderId = creditBizOrderId;
	}
	public String getCreditBizOrderId( ) {
		return this.creditBizOrderId;
	}

	public void setResultType(String resultType) {
		this.resultType = resultType;
	}
	public String getResultType( ) {
		return this.resultType;
	}

}
