package com.alipay.api.domain;

import java.util.Date;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 支付宝租车JV租车交易同步
 *
 * @author auto create
 * @since 1.0, 2026-12-21 16:31:06
 */
public class AlipayEcoMycarRentcarJvordertradeSyncModel extends AlipayObject {

	private static final long serialVersionUID = 8418374539123678943L;

	/**
	 * 券_JV金额，单位分
	 */
	@ApiField("coupon_jv_amount")
	private Long couponJvAmount;

	/**
	 * 券_商家金额，单位分
	 */
	@ApiField("coupon_merchant_amount")
	private Long couponMerchantAmount;

	/**
	 * 立减（JV）金额，单位分。
	 */
	@ApiField("instant_discount_jv_amount")
	private Long instantDiscountJvAmount;

	/**
	 * JV优惠出资总金额，单位分
	 */
	@ApiField("jv_discount_amount")
	private Long jvDiscountAmount;

	/**
	 * 商家活动(非JV出资)优惠金额，单位分
	 */
	@ApiField("merchant_activity_amount")
	private Long merchantActivityAmount;

	/**
	 * 用于标记支付宝用户在应用下的唯一标识
	 */
	@ApiField("open_id")
	private String openId;

	/**
	 * 订单渠道
	 */
	@ApiField("order_channel")
	private String orderChannel;

	/**
	 * JV租车交易所属的订单类型
	 */
	@ApiField("order_type")
	private String orderType;

	/**
	 * 非JV优惠出资总金额，单位分
	 */
	@ApiField("other_discount_amount")
	private Long otherDiscountAmount;

	/**
	 * 交易关联的JV租车主订单号
	 */
	@ApiField("out_order_no")
	private String outOrderNo;

	/**
	 * JV租车交易流水号
	 */
	@ApiField("out_trade_no")
	private String outTradeNo;

	/**
	 * JV租车交易流水对应的交易单号
	 */
	@ApiField("out_trade_order_no")
	private String outTradeOrderNo;

	/**
	 * 支付状态
	 */
	@ApiField("pay_status")
	private String payStatus;

	/**
	 * 退款状态
	 */
	@ApiField("refund_status")
	private String refundStatus;

	/**
	 * 交易金额(实付/实退)，单位分
	 */
	@ApiField("total_amount")
	private Long totalAmount;

	/**
	 * 总优惠金额，单位分
	 */
	@ApiField("total_discount_amount")
	private Long totalDiscountAmount;

	/**
	 * 原交易单总金额，单位分
	 */
	@ApiField("trade_amount")
	private Long tradeAmount;

	/**
	 * 发生交易的小程序appId
	 */
	@ApiField("trade_app_id")
	private String tradeAppId;

	/**
	 * 发生交易的小程序名称
	 */
	@ApiField("trade_app_name")
	private String tradeAppName;

	/**
	 * 支付宝交易号
	 */
	@ApiField("trade_no")
	private String tradeNo;

	/**
	 * 发生交易的商户pid
	 */
	@ApiField("trade_pid")
	private String tradePid;

	/**
	 * 交易时间
	 */
	@ApiField("trade_time")
	private Date tradeTime;

	/**
	 * 交易类型,用于区分是支付还是退款
	 */
	@ApiField("trade_type")
	private String tradeType;

	/**
	 * 支付宝用户的userId。
	 */
	@ApiField("user_id")
	private String userId;

	public Long getCouponJvAmount() {
		return this.couponJvAmount;
	}
	public void setCouponJvAmount(Long couponJvAmount) {
		this.couponJvAmount = couponJvAmount;
	}

	public Long getCouponMerchantAmount() {
		return this.couponMerchantAmount;
	}
	public void setCouponMerchantAmount(Long couponMerchantAmount) {
		this.couponMerchantAmount = couponMerchantAmount;
	}

	public Long getInstantDiscountJvAmount() {
		return this.instantDiscountJvAmount;
	}
	public void setInstantDiscountJvAmount(Long instantDiscountJvAmount) {
		this.instantDiscountJvAmount = instantDiscountJvAmount;
	}

	public Long getJvDiscountAmount() {
		return this.jvDiscountAmount;
	}
	public void setJvDiscountAmount(Long jvDiscountAmount) {
		this.jvDiscountAmount = jvDiscountAmount;
	}

	public Long getMerchantActivityAmount() {
		return this.merchantActivityAmount;
	}
	public void setMerchantActivityAmount(Long merchantActivityAmount) {
		this.merchantActivityAmount = merchantActivityAmount;
	}

	public String getOpenId() {
		return this.openId;
	}
	public void setOpenId(String openId) {
		this.openId = openId;
	}

	public String getOrderChannel() {
		return this.orderChannel;
	}
	public void setOrderChannel(String orderChannel) {
		this.orderChannel = orderChannel;
	}

	public String getOrderType() {
		return this.orderType;
	}
	public void setOrderType(String orderType) {
		this.orderType = orderType;
	}

	public Long getOtherDiscountAmount() {
		return this.otherDiscountAmount;
	}
	public void setOtherDiscountAmount(Long otherDiscountAmount) {
		this.otherDiscountAmount = otherDiscountAmount;
	}

	public String getOutOrderNo() {
		return this.outOrderNo;
	}
	public void setOutOrderNo(String outOrderNo) {
		this.outOrderNo = outOrderNo;
	}

	public String getOutTradeNo() {
		return this.outTradeNo;
	}
	public void setOutTradeNo(String outTradeNo) {
		this.outTradeNo = outTradeNo;
	}

	public String getOutTradeOrderNo() {
		return this.outTradeOrderNo;
	}
	public void setOutTradeOrderNo(String outTradeOrderNo) {
		this.outTradeOrderNo = outTradeOrderNo;
	}

	public String getPayStatus() {
		return this.payStatus;
	}
	public void setPayStatus(String payStatus) {
		this.payStatus = payStatus;
	}

	public String getRefundStatus() {
		return this.refundStatus;
	}
	public void setRefundStatus(String refundStatus) {
		this.refundStatus = refundStatus;
	}

	public Long getTotalAmount() {
		return this.totalAmount;
	}
	public void setTotalAmount(Long totalAmount) {
		this.totalAmount = totalAmount;
	}

	public Long getTotalDiscountAmount() {
		return this.totalDiscountAmount;
	}
	public void setTotalDiscountAmount(Long totalDiscountAmount) {
		this.totalDiscountAmount = totalDiscountAmount;
	}

	public Long getTradeAmount() {
		return this.tradeAmount;
	}
	public void setTradeAmount(Long tradeAmount) {
		this.tradeAmount = tradeAmount;
	}

	public String getTradeAppId() {
		return this.tradeAppId;
	}
	public void setTradeAppId(String tradeAppId) {
		this.tradeAppId = tradeAppId;
	}

	public String getTradeAppName() {
		return this.tradeAppName;
	}
	public void setTradeAppName(String tradeAppName) {
		this.tradeAppName = tradeAppName;
	}

	public String getTradeNo() {
		return this.tradeNo;
	}
	public void setTradeNo(String tradeNo) {
		this.tradeNo = tradeNo;
	}

	public String getTradePid() {
		return this.tradePid;
	}
	public void setTradePid(String tradePid) {
		this.tradePid = tradePid;
	}

	public Date getTradeTime() {
		return this.tradeTime;
	}
	public void setTradeTime(Date tradeTime) {
		this.tradeTime = tradeTime;
	}

	public String getTradeType() {
		return this.tradeType;
	}
	public void setTradeType(String tradeType) {
		this.tradeType = tradeType;
	}

	public String getUserId() {
		return this.userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}

}
