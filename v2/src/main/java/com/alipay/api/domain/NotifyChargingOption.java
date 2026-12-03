package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 即刻收收费档位
 *
 * @author auto create
 * @since 1.0, 2026-11-30 16:54:28
 */
public class NotifyChargingOption extends AlipayObject {

	private static final long serialVersionUID = 8137524162288118226L;

	/**
	 * 档位计费模式
	 */
	@ApiField("billing_mode")
	private String billingMode;

	/**
	 * 档位币种
	 */
	@ApiField("currency")
	private String currency;

	/**
	 * 档位名称
	 */
	@ApiField("display_name")
	private String displayName;

	/**
	 * 档位周期，当前支持周/月/季/年，四种时长选择
	 */
	@ApiField("duration_period")
	private String durationPeriod;

	/**
	 * 档位权益规则类型PERPETUAL、FIXED_DURATION、QUOTA
	 */
	@ApiField("entitlement_rule")
	private String entitlementRule;

	/**
	 * 价格计划ID
	 */
	@ApiField("plan_id")
	private String planId;

	/**
	 * 档位价格，单位元
	 */
	@ApiField("price")
	private String price;

	/**
	 * 档位价格版本号
	 */
	@ApiField("price_version")
	private Long priceVersion;

	/**
	 * 档位包含额度，单位个/次
	 */
	@ApiField("quota_amount")
	private Long quotaAmount;

	/**
	 * 档位额度单位
	 */
	@ApiField("quota_unit")
	private String quotaUnit;

	/**
	 * 价格档位ID
	 */
	@ApiField("sku_id")
	private String skuId;

	public String getBillingMode() {
		return this.billingMode;
	}
	public void setBillingMode(String billingMode) {
		this.billingMode = billingMode;
	}

	public String getCurrency() {
		return this.currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public String getDisplayName() {
		return this.displayName;
	}
	public void setDisplayName(String displayName) {
		this.displayName = displayName;
	}

	public String getDurationPeriod() {
		return this.durationPeriod;
	}
	public void setDurationPeriod(String durationPeriod) {
		this.durationPeriod = durationPeriod;
	}

	public String getEntitlementRule() {
		return this.entitlementRule;
	}
	public void setEntitlementRule(String entitlementRule) {
		this.entitlementRule = entitlementRule;
	}

	public String getPlanId() {
		return this.planId;
	}
	public void setPlanId(String planId) {
		this.planId = planId;
	}

	public String getPrice() {
		return this.price;
	}
	public void setPrice(String price) {
		this.price = price;
	}

	public Long getPriceVersion() {
		return this.priceVersion;
	}
	public void setPriceVersion(Long priceVersion) {
		this.priceVersion = priceVersion;
	}

	public Long getQuotaAmount() {
		return this.quotaAmount;
	}
	public void setQuotaAmount(Long quotaAmount) {
		this.quotaAmount = quotaAmount;
	}

	public String getQuotaUnit() {
		return this.quotaUnit;
	}
	public void setQuotaUnit(String quotaUnit) {
		this.quotaUnit = quotaUnit;
	}

	public String getSkuId() {
		return this.skuId;
	}
	public void setSkuId(String skuId) {
		this.skuId = skuId;
	}

}
