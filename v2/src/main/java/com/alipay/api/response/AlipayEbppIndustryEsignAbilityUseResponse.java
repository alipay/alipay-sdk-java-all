package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.ebpp.industry.esign.ability.use response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-06 15:02:59
 */
public class AlipayEbppIndustryEsignAbilityUseResponse extends AlipayResponse {

	private static final long serialVersionUID = 7688648934199547394L;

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
