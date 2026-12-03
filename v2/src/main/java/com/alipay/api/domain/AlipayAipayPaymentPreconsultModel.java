package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * AI支付前置咨询服务
 *
 * @author auto create
 * @since 1.0, 2026-11-17 15:17:58
 */
public class AlipayAipayPaymentPreconsultModel extends AlipayObject {

	private static final long serialVersionUID = 4119736664484799543L;

	/**
	 * 业务标识
	 */
	@ApiField("biz_identity")
	private String bizIdentity;

	/**
	 * null
	 */
	@ApiListField("biz_order_list")
	@ApiField("ai_pay_consult_biz_order_request")
	private List<AiPayConsultBizOrderRequest> bizOrderList;

	/**
	 * 业务场景
	 */
	@ApiField("biz_scene")
	private String bizScene;

	/**
	 * 商户优惠金额，单位为元
	 */
	@ApiField("merchant_discount_amount")
	private String merchantDiscountAmount;

	/**
	 * 订单金额，单位为元
	 */
	@ApiField("order_amount")
	private String orderAmount;

	/**
	 * 用户身份
	 */
	@ApiField("user_identity")
	private UserIdentityData userIdentity;

	public String getBizIdentity() {
		return this.bizIdentity;
	}
	public void setBizIdentity(String bizIdentity) {
		this.bizIdentity = bizIdentity;
	}

	public List<AiPayConsultBizOrderRequest> getBizOrderList() {
		return this.bizOrderList;
	}
	public void setBizOrderList(List<AiPayConsultBizOrderRequest> bizOrderList) {
		this.bizOrderList = bizOrderList;
	}

	public String getBizScene() {
		return this.bizScene;
	}
	public void setBizScene(String bizScene) {
		this.bizScene = bizScene;
	}

	public String getMerchantDiscountAmount() {
		return this.merchantDiscountAmount;
	}
	public void setMerchantDiscountAmount(String merchantDiscountAmount) {
		this.merchantDiscountAmount = merchantDiscountAmount;
	}

	public String getOrderAmount() {
		return this.orderAmount;
	}
	public void setOrderAmount(String orderAmount) {
		this.orderAmount = orderAmount;
	}

	public UserIdentityData getUserIdentity() {
		return this.userIdentity;
	}
	public void setUserIdentity(UserIdentityData userIdentity) {
		this.userIdentity = userIdentity;
	}

}
