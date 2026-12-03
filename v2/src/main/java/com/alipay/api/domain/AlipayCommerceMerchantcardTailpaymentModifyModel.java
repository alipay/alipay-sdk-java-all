package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 修改尾款
 *
 * @author auto create
 * @since 1.0, 2026-11-12 17:48:03
 */
public class AlipayCommerceMerchantcardTailpaymentModifyModel extends AlipayObject {

	private static final long serialVersionUID = 8417214576645938378L;

	/**
	 * 二维码有效时间.单位：小时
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
	 * 当尾款核销后需要结算到指定门店的时候，传入该值。
	 */
	@ApiField("settle_shop_id")
	private String settleShopId;

	/**
	 * 尾款id
	 */
	@ApiField("tail_payment_id")
	private String tailPaymentId;

	/**
	 * 尾款价格，单位元
	 */
	@ApiField("tail_payment_order_price_yuan")
	private String tailPaymentOrderPriceYuan;

	/**
	 * 当main_order_type=MERCHANT的时候必传，传入的值必须是已经开通的类目的三级类目节点code
	 */
	@ApiField("third_category_code")
	private String thirdCategoryCode;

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

	public String getTailPaymentId() {
		return this.tailPaymentId;
	}
	public void setTailPaymentId(String tailPaymentId) {
		this.tailPaymentId = tailPaymentId;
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
