package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 订阅迁移查询
 *
 * @author auto create
 * @since 1.0, 2026-10-29 15:42:56
 */
public class AlipayTradeSubscriptionMigrationQueryModel extends AlipayObject {

	private static final long serialVersionUID = 4481742835266894443L;

	/**
	 * 支付宝系统中用以唯一标识用户签约记录的编号
	 */
	@ApiField("agreement_no")
	private String agreementNo;

	/**
	 * 客户id，客户创建接口（alipay.trade.customer.create）返回的客户id
	 */
	@ApiField("customer_id")
	private String customerId;

	public String getAgreementNo() {
		return this.agreementNo;
	}
	public void setAgreementNo(String agreementNo) {
		this.agreementNo = agreementNo;
	}

	public String getCustomerId() {
		return this.customerId;
	}
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

}
