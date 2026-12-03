package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 订阅创建
 *
 * @author auto create
 * @since 1.0, 2026-12-01 14:13:04
 */
public class AlipayTradeSubscriptionCreateModel extends AlipayObject {

	private static final long serialVersionUID = 2735766138539876399L;

	/**
	 * CHECK_OUT_PAGE代表聚合收银模式，默认可不传
	 */
	@ApiField("cashier_mode")
	private String cashierMode;

	/**
	 * 客户id，客户创建接口（alipay.trade.customer.create）返回的客户id
	 */
	@ApiField("customer_id")
	private String customerId;

	/**
	 * 有限枚举，托管扣款类型，默认为SUBSCRIBE_DEDUCT。1.SUBSCRIBE_DEDUCT：托管模式（支付宝自动扣款，默认）；2.MERCHANT_DEDUCT：非托管模式（商户自助扣款）
	 */
	@ApiField("deduct_type")
	private String deductType;

	/**
	 * 订阅生效的类型，默认为IMMEDIATE_EFFECTIVE。
	 */
	@ApiField("effective_type")
	private String effectiveType;

	/**
	 * 扩展参数，用于订阅特殊能力的传参，使用方式详见具体场景接入指南
	 */
	@ApiField("extend_params")
	private String extendParams;

	/**
	 * 【仅对部分商户开放】首周期天数
	 */
	@ApiField("first_period_days")
	private Long firstPeriodDays;

	/**
	 * 宽限期天数：试用期天数设置为非负整数
	 */
	@ApiField("grace_period_days")
	private Long gracePeriodDays;

	/**
	 * null
	 */
	@ApiListField("items")
	@ApiField("subscription_item")
	private List<SubscriptionItem> items;

	/**
	 * 商户可通过此字段进行订阅信息的自定义传参，订阅生效后不可修改，将在全链路通知或查询中返回
	 */
	@ApiField("metadata")
	private String metadata;

	/**
	 * 支付金额，单位分；
仅用于商户自定义金额，若传了该值，用户实际支付金额会以该值为准
	 */
	@ApiField("pay_amount")
	private Long payAmount;

	/**
	 * 【仅对部分商户开放】
若为「单笔升级连续订阅」，必填。
参数格式为：
YYYY-MM-DD
周期订阅正式生效的时间。
月维度下，订阅到期时间，统一按照23:59:59进行默认处理。
	 */
	@ApiField("scheduled_effective_time")
	private String scheduledEffectiveTime;

	/**
	 * 二级商户ID
	 */
	@ApiField("smid")
	private String smid;

	/**
	 * 订单标题，请规范命名，避免文字、数字长度冗余。用户签约页中，对客展示字段为商品名称。
	 */
	@ApiField("subscribe_title")
	private String subscribeTitle;

	/**
	 * 用于签约页展示，若不传该字段，则展示默认文案。
低价试用场景文案："{pay_amount}元试用{trial_period_days}天"；免费试用场景文案："免费试用{trial_period_days}天
	 */
	@ApiField("trial_desc")
	private String trialDesc;

	/**
	 * 试用期天数：试用期天数设置为正整数，通常建议试用期天数3-7天
	 */
	@ApiField("trial_period_days")
	private Long trialPeriodDays;

	public String getCashierMode() {
		return this.cashierMode;
	}
	public void setCashierMode(String cashierMode) {
		this.cashierMode = cashierMode;
	}

	public String getCustomerId() {
		return this.customerId;
	}
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	public String getDeductType() {
		return this.deductType;
	}
	public void setDeductType(String deductType) {
		this.deductType = deductType;
	}

	public String getEffectiveType() {
		return this.effectiveType;
	}
	public void setEffectiveType(String effectiveType) {
		this.effectiveType = effectiveType;
	}

	public String getExtendParams() {
		return this.extendParams;
	}
	public void setExtendParams(String extendParams) {
		this.extendParams = extendParams;
	}

	public Long getFirstPeriodDays() {
		return this.firstPeriodDays;
	}
	public void setFirstPeriodDays(Long firstPeriodDays) {
		this.firstPeriodDays = firstPeriodDays;
	}

	public Long getGracePeriodDays() {
		return this.gracePeriodDays;
	}
	public void setGracePeriodDays(Long gracePeriodDays) {
		this.gracePeriodDays = gracePeriodDays;
	}

	public List<SubscriptionItem> getItems() {
		return this.items;
	}
	public void setItems(List<SubscriptionItem> items) {
		this.items = items;
	}

	public String getMetadata() {
		return this.metadata;
	}
	public void setMetadata(String metadata) {
		this.metadata = metadata;
	}

	public Long getPayAmount() {
		return this.payAmount;
	}
	public void setPayAmount(Long payAmount) {
		this.payAmount = payAmount;
	}

	public String getScheduledEffectiveTime() {
		return this.scheduledEffectiveTime;
	}
	public void setScheduledEffectiveTime(String scheduledEffectiveTime) {
		this.scheduledEffectiveTime = scheduledEffectiveTime;
	}

	public String getSmid() {
		return this.smid;
	}
	public void setSmid(String smid) {
		this.smid = smid;
	}

	public String getSubscribeTitle() {
		return this.subscribeTitle;
	}
	public void setSubscribeTitle(String subscribeTitle) {
		this.subscribeTitle = subscribeTitle;
	}

	public String getTrialDesc() {
		return this.trialDesc;
	}
	public void setTrialDesc(String trialDesc) {
		this.trialDesc = trialDesc;
	}

	public Long getTrialPeriodDays() {
		return this.trialPeriodDays;
	}
	public void setTrialPeriodDays(Long trialPeriodDays) {
		this.trialPeriodDays = trialPeriodDays;
	}

}
