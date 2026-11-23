package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 周期金额
 *
 * @author auto create
 * @since 1.0, 2026-11-07 11:04:30
 */
public class PrepayPeriodAmount extends AlipayObject {

	private static final long serialVersionUID = 8748836489361428848L;

	/**
	 * 该周期金额（分、整数；贵方算好返回，含优惠策略等）
	 */
	@ApiField("amount")
	private Long amount;

	/**
	 * 月数（如 3/6/12，对齐 months_options）
	 */
	@ApiField("months")
	private Long months;

	public Long getAmount() {
		return this.amount;
	}
	public void setAmount(Long amount) {
		this.amount = amount;
	}

	public Long getMonths() {
		return this.months;
	}
	public void setMonths(Long months) {
		this.months = months;
	}

}
