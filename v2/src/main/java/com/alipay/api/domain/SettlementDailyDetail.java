package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 结算数据天粒度明细
 *
 * @author auto create
 * @since 1.0, 2026-10-30 10:55:43
 */
public class SettlementDailyDetail extends AlipayObject {

	private static final long serialVersionUID = 1824846496464627427L;

	/**
	 * 结算金额（元），高精度展示，最高返回7位小数
	 */
	@ApiField("settlement_amount")
	private String settlementAmount;

	/**
	 * 结算日期，格式：YYYY-MM-DD
	 */
	@ApiField("settlement_date")
	private String settlementDate;

	public String getSettlementAmount() {
		return this.settlementAmount;
	}
	public void setSettlementAmount(String settlementAmount) {
		this.settlementAmount = settlementAmount;
	}

	public String getSettlementDate() {
		return this.settlementDate;
	}
	public void setSettlementDate(String settlementDate) {
		this.settlementDate = settlementDate;
	}

}
