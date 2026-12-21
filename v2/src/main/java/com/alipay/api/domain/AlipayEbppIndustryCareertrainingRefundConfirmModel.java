package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 用户退款确认接口
 *
 * @author auto create
 * @since 1.0, 2026-12-17 15:44:30
 */
public class AlipayEbppIndustryCareertrainingRefundConfirmModel extends AlipayObject {

	private static final long serialVersionUID = 2498525192358943333L;

	/**
	 * 操作动作
	 */
	@ApiField("action")
	private String action;

	/**
	 * 业务订单号
	 */
	@ApiField("order_no")
	private String orderNo;

	/**
	 * 备注
	 */
	@ApiField("remark")
	private String remark;

	public String getAction() {
		return this.action;
	}
	public void setAction(String action) {
		this.action = action;
	}

	public String getOrderNo() {
		return this.orderNo;
	}
	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}

	public String getRemark() {
		return this.remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}

}
