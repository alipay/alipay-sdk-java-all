package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 积分有效期原始配置，不自行计算失效日。
 *
 * @author auto create
 * @since 1.0, 2026-12-11 13:58:01
 */
public class PointStorePointValidity extends AlipayObject {

	private static final long serialVersionUID = 8722215447967394421L;

	/**
	 * FIXED_DATE时返回，格式yyyy-MM-dd。
	 */
	@ApiField("date")
	private String date;

	/**
	 * AFTER_GRANT_DAYS时返回。
	 */
	@ApiField("days")
	private Long days;

	/**
	 * UNLIMITED不限、FIXED_DATE固定日期、AFTER_GRANT_DAYS发放后天数。
	 */
	@ApiField("mode")
	private String mode;

	public String getDate() {
		return this.date;
	}
	public void setDate(String date) {
		this.date = date;
	}

	public Long getDays() {
		return this.days;
	}
	public void setDays(Long days) {
		this.days = days;
	}

	public String getMode() {
		return this.mode;
	}
	public void setMode(String mode) {
		this.mode = mode;
	}

}
