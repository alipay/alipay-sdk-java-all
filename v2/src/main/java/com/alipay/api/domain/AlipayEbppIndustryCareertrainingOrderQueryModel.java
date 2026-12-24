package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 订单详情查询
 *
 * @author auto create
 * @since 1.0, 2026-12-17 15:48:04
 */
public class AlipayEbppIndustryCareertrainingOrderQueryModel extends AlipayObject {

	private static final long serialVersionUID = 5283573131539497124L;

	/**
	 * 业务订单号
	 */
	@ApiField("order_no")
	private String orderNo;

	public String getOrderNo() {
		return this.orderNo;
	}
	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}

}
