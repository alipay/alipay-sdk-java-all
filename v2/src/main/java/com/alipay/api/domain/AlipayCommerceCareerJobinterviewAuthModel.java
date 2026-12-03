package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * AI面试-获取面试报告访问凭证
 *
 * @author auto create
 * @since 1.0, 2026-11-16 12:58:01
 */
public class AlipayCommerceCareerJobinterviewAuthModel extends AlipayObject {

	private static final long serialVersionUID = 4884338347167914941L;

	/**
	 * 平台面试订单号，由AI面试系统生成，与out_biz_no一对一关联。
	 */
	@ApiField("order_no")
	private String orderNo;

	/**
	 * 由商户系统提供，一场面试固定使用一个值。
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
