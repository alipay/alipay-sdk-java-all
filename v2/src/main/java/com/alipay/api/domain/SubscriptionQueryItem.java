package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 订阅查询场景下项目列表
 *
 * @author auto create
 * @since 1.0, 2026-12-01 13:22:10
 */
public class SubscriptionQueryItem extends AlipayObject {

	private static final long serialVersionUID = 2161783553985781646L;

	/**
	 * 续费模式代表用户后续续费的支付方式，只在订阅的聚合收银模式下才会返回该字段
	 */
	@ApiField("charge_mode")
	private String chargeMode;

	/**
	 * 优惠编码
	 */
	@ApiField("coupon_id")
	private String couponId;

	/**
	 * 创建时间
	 */
	@ApiField("created")
	private String created;

	/**
	 * 折扣优惠金额,单位分
	 */
	@ApiField("discount_amount")
	private String discountAmount;

	/**
	 * 订阅id
	 */
	@ApiField("item_id")
	private String itemId;

	/**
	 * 订阅项周期截止时间
	 */
	@ApiField("period_end")
	private String periodEnd;

	/**
	 * 订阅项周期开始时间
	 */
	@ApiField("period_start")
	private String periodStart;

	/**
	 * 商品价格模型
	 */
	@ApiField("price")
	private NexusPayPrice price;

	/**
	 * 订阅价格项目数量，单位个
	 */
	@ApiField("quantity")
	private Long quantity;

	/**
	 * 叠加状态
	 */
	@ApiField("status")
	private String status;

	public String getChargeMode() {
		return this.chargeMode;
	}
	public void setChargeMode(String chargeMode) {
		this.chargeMode = chargeMode;
	}

	public String getCouponId() {
		return this.couponId;
	}
	public void setCouponId(String couponId) {
		this.couponId = couponId;
	}

	public String getCreated() {
		return this.created;
	}
	public void setCreated(String created) {
		this.created = created;
	}

	public String getDiscountAmount() {
		return this.discountAmount;
	}
	public void setDiscountAmount(String discountAmount) {
		this.discountAmount = discountAmount;
	}

	public String getItemId() {
		return this.itemId;
	}
	public void setItemId(String itemId) {
		this.itemId = itemId;
	}

	public String getPeriodEnd() {
		return this.periodEnd;
	}
	public void setPeriodEnd(String periodEnd) {
		this.periodEnd = periodEnd;
	}

	public String getPeriodStart() {
		return this.periodStart;
	}
	public void setPeriodStart(String periodStart) {
		this.periodStart = periodStart;
	}

	public NexusPayPrice getPrice() {
		return this.price;
	}
	public void setPrice(NexusPayPrice price) {
		this.price = price;
	}

	public Long getQuantity() {
		return this.quantity;
	}
	public void setQuantity(Long quantity) {
		this.quantity = quantity;
	}

	public String getStatus() {
		return this.status;
	}
	public void setStatus(String status) {
		this.status = status;
	}

}
