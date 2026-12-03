package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 订阅修改
 *
 * @author auto create
 * @since 1.0, 2026-12-01 13:23:01
 */
public class AlipayTradeSubscriptionModifyModel extends AlipayObject {

	private static final long serialVersionUID = 1447661796936942454L;

	/**
	 * 是否在周期结束时取消，仅用于取消/取消后恢复订阅，其他场景无需使用。
true：CANCEL场景下传true表示在当前计费周期结束后取消订阅；
false：CANCEL场景传false表示立即取消并发起退款，REVERT_CANCEL场景下需传false；具体使用方式详见接入指南。
	 */
	@ApiField("cancel_at_period_end")
	private Boolean cancelAtPeriodEnd;

	/**
	 * CHECK_OUT_PAGE代表聚合收银模式，默认可不传
	 */
	@ApiField("cashier_mode")
	private String cashierMode;

	/**
	 * 更新描述，若无特殊需求，无需使用该字段
	 */
	@ApiField("description")
	private String description;

	/**
	 * 扩展参数，用于订阅特殊能力的传参，使用方式详见具体场景接入指南
	 */
	@ApiField("extend_params")
	private String extendParams;

	/**
	 * 宽限期天数
	 */
	@ApiField("grace_period_days")
	private Long gracePeriodDays;

	/**
	 * 叠加天数。每次调用增加insert_days天数。能力仅对受邀商家开放。
	 */
	@ApiField("insert_days")
	private Long insertDays;

	/**
	 * null
	 */
	@ApiListField("items")
	@ApiField("subscription_item")
	private List<SubscriptionItem> items;

	/**
	 * UPGRADE：升级，DOWNGRADE：降级，
取消：CANCEL，
取消后恢复：REVERT_CANCEL，INCREASE_QUANTITY-席位商品数量扩容，DECREASE_QUANTITY-席位商品数量缩容，UPDATE_GRACE_PERIOD-修改宽限期天数，ADJUST_BILLING-修改下一期金额，如若不传则视为UPGRADE，具体使用方式详见接入指南。
	 */
	@ApiField("modify_type")
	private String modifyType;

	/**
	 * 自定义下一期扣款金额（单位：分）。必须不高于商品原价，传0表示下期免费。modify_type为ADJUST_BILLING时，与 coupon_id 至少传一项，若同时传，则下期扣款金额以next_billing_amount为准，coupon_id仅影响后续周期（除下一期）的扣款金额
	 */
	@ApiField("next_billing_amount")
	private Long nextBillingAmount;

	/**
	 * 商户请求号，用于幂等
	 */
	@ApiField("out_request_no")
	private String outRequestNo;

	/**
	 * 支付金额，单位分； 仅用于商户自定义金额，若传了该值，用户实际支付金额会以该值为准，目前仅用于普通订阅升级场景，具体使用方式详见接入指南。
	 */
	@ApiField("pay_amount")
	private Long payAmount;

	/**
	 * 是否保持计费周期不变，当前仅用于升级场景
true：周期不变
false：重置周期，具体使用方式详见接入指南。
	 */
	@ApiField("preserve_billing_cycle")
	private Boolean preserveBillingCycle;

	/**
	 * 取消并退款场景下使用：
不传: 系统按照时间规则计算残值作为退款金额;
自定义传入: 按商家指定的金额退款，0表示直接取消不退款;
	 */
	@ApiField("refund_amount")
	private Long refundAmount;

	/**
	 * 直付通场景下，可以通过该字段传入二级商户ID
	 */
	@ApiField("smid")
	private String smid;

	/**
	 * 订单标题，请规范命名，避免文字、数字长度冗余。用户签约页中，对客展示字段为商品名称。
	 */
	@ApiField("subscribe_title")
	private String subscribeTitle;

	/**
	 * 订阅id，订阅唯一标识
	 */
	@ApiField("subscription_id")
	private String subscriptionId;

	public Boolean getCancelAtPeriodEnd() {
		return this.cancelAtPeriodEnd;
	}
	public void setCancelAtPeriodEnd(Boolean cancelAtPeriodEnd) {
		this.cancelAtPeriodEnd = cancelAtPeriodEnd;
	}

	public String getCashierMode() {
		return this.cashierMode;
	}
	public void setCashierMode(String cashierMode) {
		this.cashierMode = cashierMode;
	}

	public String getDescription() {
		return this.description;
	}
	public void setDescription(String description) {
		this.description = description;
	}

	public String getExtendParams() {
		return this.extendParams;
	}
	public void setExtendParams(String extendParams) {
		this.extendParams = extendParams;
	}

	public Long getGracePeriodDays() {
		return this.gracePeriodDays;
	}
	public void setGracePeriodDays(Long gracePeriodDays) {
		this.gracePeriodDays = gracePeriodDays;
	}

	public Long getInsertDays() {
		return this.insertDays;
	}
	public void setInsertDays(Long insertDays) {
		this.insertDays = insertDays;
	}

	public List<SubscriptionItem> getItems() {
		return this.items;
	}
	public void setItems(List<SubscriptionItem> items) {
		this.items = items;
	}

	public String getModifyType() {
		return this.modifyType;
	}
	public void setModifyType(String modifyType) {
		this.modifyType = modifyType;
	}

	public Long getNextBillingAmount() {
		return this.nextBillingAmount;
	}
	public void setNextBillingAmount(Long nextBillingAmount) {
		this.nextBillingAmount = nextBillingAmount;
	}

	public String getOutRequestNo() {
		return this.outRequestNo;
	}
	public void setOutRequestNo(String outRequestNo) {
		this.outRequestNo = outRequestNo;
	}

	public Long getPayAmount() {
		return this.payAmount;
	}
	public void setPayAmount(Long payAmount) {
		this.payAmount = payAmount;
	}

	public Boolean getPreserveBillingCycle() {
		return this.preserveBillingCycle;
	}
	public void setPreserveBillingCycle(Boolean preserveBillingCycle) {
		this.preserveBillingCycle = preserveBillingCycle;
	}

	public Long getRefundAmount() {
		return this.refundAmount;
	}
	public void setRefundAmount(Long refundAmount) {
		this.refundAmount = refundAmount;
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

	public String getSubscriptionId() {
		return this.subscriptionId;
	}
	public void setSubscriptionId(String subscriptionId) {
		this.subscriptionId = subscriptionId;
	}

}
