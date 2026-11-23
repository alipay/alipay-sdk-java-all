package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 电子签服务商能力使用单笔查询
 *
 * @author auto create
 * @since 1.0, 2026-11-09 12:13:02
 */
public class AlipayEbppIndustryEsignOrderQueryModel extends AlipayObject {

	private static final long serialVersionUID = 4895888781111568777L;

	/**
	 * 核销单号
	 */
	@ApiField("order_no")
	private String orderNo;

	/**
	 * 商户单据号
	 */
	@ApiField("out_biz_no")
	private String outBizNo;

	public String getOrderNo() {
		return this.orderNo;
	}
	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}

	public String getOutBizNo() {
		return this.outBizNo;
	}
	public void setOutBizNo(String outBizNo) {
		this.outBizNo = outBizNo;
	}

}
