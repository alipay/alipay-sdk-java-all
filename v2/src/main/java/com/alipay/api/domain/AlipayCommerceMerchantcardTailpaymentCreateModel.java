package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 创建尾款
 *
 * @author auto create
 * @since 1.0, 2026-11-12 19:13:00
 */
public class AlipayCommerceMerchantcardTailpaymentCreateModel extends AlipayObject {

	private static final long serialVersionUID = 4575495815245477386L;

	/**
	 * 预约品必填；
非预约品，不用填
	 */
	@ApiField("main_booking_order_id")
	private String mainBookingOrderId;

	/**
	 * 原始订单id
	 */
	@ApiField("main_order_id")
	private String mainOrderId;

	/**
	 * 尾款的yuan's单类型
LF：表示main_order_id字段需要传入商户在安心生活的订单id
MERCHANT：表示main_order_id是商户自己的订单id
	 */
	@ApiField("main_order_type")
	private String mainOrderType;

	/**
	 * 外部订单号
	 */
	@ApiField("out_order_id")
	private String outOrderId;

	/**
	 * 单位：小时，默认为24小时
	 */
	@ApiField("pay_invalid_hours")
	private Long payInvalidHours;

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
	 * 当尾款核销后需要结算到指定门店的时候，传入该值；不传默认按照商户pid结算
	 */
	@ApiField("settle_shop_id")
	private String settleShopId;

	/**
	 * 单位：元
	 */
	@ApiField("tail_payment_order_price_yuan")
	private String tailPaymentOrderPriceYuan;

	/**
	 * 当main_order_type=MERCHANT的时候必传，传入的值必须是已经开通的类目的三级类目节点code
	 */
	@ApiField("third_category_code")
	private String thirdCategoryCode;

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

	public String getOutOrderId() {
		return this.outOrderId;
	}
	public void setOutOrderId(String outOrderId) {
		this.outOrderId = outOrderId;
	}

	public Long getPayInvalidHours() {
		return this.payInvalidHours;
	}
	public void setPayInvalidHours(Long payInvalidHours) {
		this.payInvalidHours = payInvalidHours;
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

	public String getTailPaymentOrderPriceYuan() {
		return this.tailPaymentOrderPriceYuan;
	}
	public void setTailPaymentOrderPriceYuan(String tailPaymentOrderPriceYuan) {
		this.tailPaymentOrderPriceYuan = tailPaymentOrderPriceYuan;
	}

	public String getThirdCategoryCode() {
		return this.thirdCategoryCode;
	}
	public void setThirdCategoryCode(String thirdCategoryCode) {
		this.thirdCategoryCode = thirdCategoryCode;
	}

}
