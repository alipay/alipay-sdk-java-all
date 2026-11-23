package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 资金查询
 *
 * @author auto create
 * @since 1.0, 2026-11-09 11:38:01
 */
public class AlipayTradeSaasFundQueryModel extends AlipayObject {

	private static final long serialVersionUID = 7164996757579485956L;

	/**
	 * SaaS客户ID。必须属于当前网关商户，且与资金流水所属账户关联的客户一致。
	 */
	@ApiField("customer_id")
	private String customerId;

	/**
	 * SaaS入金资金流水号。接口返回该流水的当前状态，不因已认款、已退款或超过认款截止时间而隐藏。
	 */
	@ApiField("fund_no")
	private String fundNo;

	public String getCustomerId() {
		return this.customerId;
	}
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	public String getFundNo() {
		return this.fundNo;
	}
	public void setFundNo(String fundNo) {
		this.fundNo = fundNo;
	}

}
