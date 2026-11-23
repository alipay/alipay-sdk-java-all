package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.career.openbase.esign.use response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-11 09:48:01
 */
public class AlipayCommerceCareerOpenbaseEsignUseResponse extends AlipayResponse {

	private static final long serialVersionUID = 3121428396733299564L;

	/** 
	 * 晓叶开放平台唯一核销单号
	 */
	@ApiField("order_no")
	private String orderNo;

	/** 
	 * 电子签服务商唯一单号
	 */
	@ApiField("out_biz_no")
	private String outBizNo;

	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}
	public String getOrderNo( ) {
		return this.orderNo;
	}

	public void setOutBizNo(String outBizNo) {
		this.outBizNo = outBizNo;
	}
	public String getOutBizNo( ) {
		return this.outBizNo;
	}

}
