package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-11-12 19:13:00
 */
public class LifeServiceTailPaymentOrder extends AlipayObject {

	private static final long serialVersionUID = 1692462544636519491L;

	/**
	 * 取消原因
	 */
	@ApiField("cancel_reason")
	private String cancelReason;

	/**
	 * 原始预约单id
	 */
	@ApiField("main_booking_order_id")
	private String mainBookingOrderId;

	/**
	 * 原始订单id
	 */
	@ApiField("main_order_id")
	private String mainOrderId;

	/**
	 * 尾款的主单类型
LF：表示main_order_id字段需要传入商户在安心生活的订单id
MERCHANT：表示main_order_id是商户自己的订单id
	 */
	@ApiField("main_order_type")
	private String mainOrderType;

	/**
	 * 支付宝openid,和payee_uid二选一
	 */
	@ApiField("open_id")
	private String openId;

	/**
	 * 格式：yyyy-MM-dd HH:mm:ss
	 */
	@ApiField("order_success_time")
	private String orderSuccessTime;

	/**
	 * 尾款外部单号，创建尾款单传入的
	 */
	@ApiField("out_order_id")
	private String outOrderId;

	/**
	 * 格式：yyyy-MM-dd HH:mm:ss
	 */
	@ApiField("pay_invalid_time")
	private String payInvalidTime;

	/**
	 * 尾款支付人uid，用户支付有值
	 */
	@ApiField("payee_uid")
	private String payeeUid;

	/**
	 * 服务描述
	 */
	@ApiField("service_desc")
	private String serviceDesc;

	/**
	 * null
	 */
	@ApiListField("service_programs")
	@ApiField("life_service_tail_payment_service_program")
	private List<LifeServiceTailPaymentServiceProgram> servicePrograms;

	/**
	 * 尾款结算门店，为空默认按商户结算
	 */
	@ApiField("settle_shop_id")
	private String settleShopId;

	/**
	 * 尾款id
	 */
	@ApiField("tail_payment_id")
	private String tailPaymentId;

	/**
	 * 尾款单id
	 */
	@ApiField("tail_payment_order_id")
	private String tailPaymentOrderId;

	/**
	 * 尾款单金额，单位：元
	 */
	@ApiField("tail_payment_order_price_yuan")
	private String tailPaymentOrderPriceYuan;

	/**
	 * 尾款单状态
	 */
	@ApiField("tail_payment_order_status")
	private String tailPaymentOrderStatus;

	/**
	 * 当main_order_type=MERCHANT的时候必传，传入的值必须是已经开通的类目的三级类目节点code
	 */
	@ApiField("third_category_code")
	private String thirdCategoryCode;

	public String getCancelReason() {
		return this.cancelReason;
	}
	public void setCancelReason(String cancelReason) {
		this.cancelReason = cancelReason;
	}

	public String getMainBookingOrderId() {
		return this.mainBookingOrderId;
	}
	public void setMainBookingOrderId(String mainBookingOrderId) {
		this.mainBookingOrderId = mainBookingOrderId;
	}

	public String getMainOrderId() {
		return this.mainOrderId;
	}
	public void setMainOrderId(String mainOrderId) {
		this.mainOrderId = mainOrderId;
	}

	public String getMainOrderType() {
		return this.mainOrderType;
	}
	public void setMainOrderType(String mainOrderType) {
		this.mainOrderType = mainOrderType;
	}

	public String getOpenId() {
		return this.openId;
	}
	public void setOpenId(String openId) {
		this.openId = openId;
	}

	public String getOrderSuccessTime() {
		return this.orderSuccessTime;
	}
	public void setOrderSuccessTime(String orderSuccessTime) {
		this.orderSuccessTime = orderSuccessTime;
	}

	public String getOutOrderId() {
		return this.outOrderId;
	}
	public void setOutOrderId(String outOrderId) {
		this.outOrderId = outOrderId;
	}

	public String getPayInvalidTime() {
		return this.payInvalidTime;
	}
	public void setPayInvalidTime(String payInvalidTime) {
		this.payInvalidTime = payInvalidTime;
	}

	public String getPayeeUid() {
		return this.payeeUid;
	}
	public void setPayeeUid(String payeeUid) {
		this.payeeUid = payeeUid;
	}

	public String getServiceDesc() {
		return this.serviceDesc;
	}
	public void setServiceDesc(String serviceDesc) {
		this.serviceDesc = serviceDesc;
	}

	public List<LifeServiceTailPaymentServiceProgram> getServicePrograms() {
		return this.servicePrograms;
	}
	public void setServicePrograms(List<LifeServiceTailPaymentServiceProgram> servicePrograms) {
		this.servicePrograms = servicePrograms;
	}

	public String getSettleShopId() {
		return this.settleShopId;
	}
	public void setSettleShopId(String settleShopId) {
		this.settleShopId = settleShopId;
	}

	public String getTailPaymentId() {
		return this.tailPaymentId;
	}
	public void setTailPaymentId(String tailPaymentId) {
		this.tailPaymentId = tailPaymentId;
	}

	public String getTailPaymentOrderId() {
		return this.tailPaymentOrderId;
	}
	public void setTailPaymentOrderId(String tailPaymentOrderId) {
		this.tailPaymentOrderId = tailPaymentOrderId;
	}

	public String getTailPaymentOrderPriceYuan() {
		return this.tailPaymentOrderPriceYuan;
	}
	public void setTailPaymentOrderPriceYuan(String tailPaymentOrderPriceYuan) {
		this.tailPaymentOrderPriceYuan = tailPaymentOrderPriceYuan;
	}

	public String getTailPaymentOrderStatus() {
		return this.tailPaymentOrderStatus;
	}
	public void setTailPaymentOrderStatus(String tailPaymentOrderStatus) {
		this.tailPaymentOrderStatus = tailPaymentOrderStatus;
	}

	public String getThirdCategoryCode() {
		return this.thirdCategoryCode;
	}
	public void setThirdCategoryCode(String thirdCategoryCode) {
		this.thirdCategoryCode = thirdCategoryCode;
	}

}
