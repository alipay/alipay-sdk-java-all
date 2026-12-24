package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 自动充签约状态查询
 *
 * @author auto create
 * @since 1.0, 2026-12-23 14:41:48
 */
public class AlipayCommerceAcommunicationAutotopupSignstatusQueryModel extends AlipayObject {

	private static final long serialVersionUID = 2683493389514991968L;

	/**
	 * crm单号
	 */
	@ApiField("crm_order_no")
	private String crmOrderNo;

	/**
	 * 手机号
	 */
	@ApiField("mobile")
	private String mobile;

	public String getCrmOrderNo() {
		return this.crmOrderNo;
	}
	public void setCrmOrderNo(String crmOrderNo) {
		this.crmOrderNo = crmOrderNo;
	}

	public String getMobile() {
		return this.mobile;
	}
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

}
