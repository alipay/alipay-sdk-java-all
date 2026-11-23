package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.nfcmarketing.cashback.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-07 19:53:00
 */
public class AlipayCommerceNfcmarketingCashbackQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 5319147254729872462L;

	/** 
	 * 待提现金额允许转为可提现的日期
	 */
	@ApiField("available_date")
	private String availableDate;

	/** 
	 * 业务发生时间
	 */
	@ApiField("business_time")
	private String businessTime;

	/** 
	 * 最终计算返现金额
	 */
	@ApiField("calculated_cashback_amount")
	private Long calculatedCashbackAmount;

	/** 
	 * 返现资格或金额计算原因
	 */
	@ApiField("calculated_cashback_amount_reason")
	private String calculatedCashbackAmountReason;

	/** 
	 * 返现活动业务编码
	 */
	@ApiField("campaign_code")
	private String campaignCode;

	/** 
	 * 活动配置版本号
	 */
	@ApiField("campaign_config_version")
	private Long campaignConfigVersion;

	/** 
	 * 用户返现单全局业务编号
	 */
	@ApiField("cashback_id")
	private String cashbackId;

	/** 
	 * 返现资金状态
	 */
	@ApiField("cashback_status")
	private String cashbackStatus;

	/** 
	 * 返现发放时间
	 */
	@ApiField("cashback_time")
	private String cashbackTime;

	/** 
	 * 预计失效时间
	 */
	@ApiField("expect_expire_time")
	private String expectExpireTime;

	/** 
	 * 扩展参数
	 */
	@ApiField("ext_info")
	private String extInfo;

	/** 
	 * 已失效返现金额
	 */
	@ApiField("invalid_cashback_amount")
	private Long invalidCashbackAmount;

	/** 
	 * 金额失效或关闭原因
	 */
	@ApiField("invalid_cashback_amount_reason")
	private String invalidCashbackAmountReason;

	/** 
	 * 支付宝用户id
	 */
	@ApiField("open_id")
	private String openId;

	/** 
	 * 订单来源
	 */
	@ApiField("order_business")
	private String orderBusiness;

	/** 
	 * 订单id
	 */
	@ApiField("order_id")
	private String orderId;

	/** 
	 * 订单付款完成时间
	 */
	@ApiField("order_paid_time")
	private String orderPaidTime;

	/** 
	 * 合作方标识
	 */
	@ApiField("partner")
	private String partner;

	/** 
	 * 商品id
	 */
	@ApiField("product_id")
	private String productId;

	/** 
	 * 商品供给类型
	 */
	@ApiField("product_type")
	private String productType;

	/** 
	 * 支付宝用户id
	 */
	@ApiField("user_id")
	private String userId;

	/** 
	 * 用户跳转商品时间
	 */
	@ApiField("user_jump_time")
	private String userJumpTime;

	public void setAvailableDate(String availableDate) {
		this.availableDate = availableDate;
	}
	public String getAvailableDate( ) {
		return this.availableDate;
	}

	public void setBusinessTime(String businessTime) {
		this.businessTime = businessTime;
	}
	public String getBusinessTime( ) {
		return this.businessTime;
	}

	public void setCalculatedCashbackAmount(Long calculatedCashbackAmount) {
		this.calculatedCashbackAmount = calculatedCashbackAmount;
	}
	public Long getCalculatedCashbackAmount( ) {
		return this.calculatedCashbackAmount;
	}

	public void setCalculatedCashbackAmountReason(String calculatedCashbackAmountReason) {
		this.calculatedCashbackAmountReason = calculatedCashbackAmountReason;
	}
	public String getCalculatedCashbackAmountReason( ) {
		return this.calculatedCashbackAmountReason;
	}

	public void setCampaignCode(String campaignCode) {
		this.campaignCode = campaignCode;
	}
	public String getCampaignCode( ) {
		return this.campaignCode;
	}

	public void setCampaignConfigVersion(Long campaignConfigVersion) {
		this.campaignConfigVersion = campaignConfigVersion;
	}
	public Long getCampaignConfigVersion( ) {
		return this.campaignConfigVersion;
	}

	public void setCashbackId(String cashbackId) {
		this.cashbackId = cashbackId;
	}
	public String getCashbackId( ) {
		return this.cashbackId;
	}

	public void setCashbackStatus(String cashbackStatus) {
		this.cashbackStatus = cashbackStatus;
	}
	public String getCashbackStatus( ) {
		return this.cashbackStatus;
	}

	public void setCashbackTime(String cashbackTime) {
		this.cashbackTime = cashbackTime;
	}
	public String getCashbackTime( ) {
		return this.cashbackTime;
	}

	public void setExpectExpireTime(String expectExpireTime) {
		this.expectExpireTime = expectExpireTime;
	}
	public String getExpectExpireTime( ) {
		return this.expectExpireTime;
	}

	public void setExtInfo(String extInfo) {
		this.extInfo = extInfo;
	}
	public String getExtInfo( ) {
		return this.extInfo;
	}

	public void setInvalidCashbackAmount(Long invalidCashbackAmount) {
		this.invalidCashbackAmount = invalidCashbackAmount;
	}
	public Long getInvalidCashbackAmount( ) {
		return this.invalidCashbackAmount;
	}

	public void setInvalidCashbackAmountReason(String invalidCashbackAmountReason) {
		this.invalidCashbackAmountReason = invalidCashbackAmountReason;
	}
	public String getInvalidCashbackAmountReason( ) {
		return this.invalidCashbackAmountReason;
	}

	public void setOpenId(String openId) {
		this.openId = openId;
	}
	public String getOpenId( ) {
		return this.openId;
	}

	public void setOrderBusiness(String orderBusiness) {
		this.orderBusiness = orderBusiness;
	}
	public String getOrderBusiness( ) {
		return this.orderBusiness;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}
	public String getOrderId( ) {
		return this.orderId;
	}

	public void setOrderPaidTime(String orderPaidTime) {
		this.orderPaidTime = orderPaidTime;
	}
	public String getOrderPaidTime( ) {
		return this.orderPaidTime;
	}

	public void setPartner(String partner) {
		this.partner = partner;
	}
	public String getPartner( ) {
		return this.partner;
	}

	public void setProductId(String productId) {
		this.productId = productId;
	}
	public String getProductId( ) {
		return this.productId;
	}

	public void setProductType(String productType) {
		this.productType = productType;
	}
	public String getProductType( ) {
		return this.productType;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getUserId( ) {
		return this.userId;
	}

	public void setUserJumpTime(String userJumpTime) {
		this.userJumpTime = userJumpTime;
	}
	public String getUserJumpTime( ) {
		return this.userJumpTime;
	}

}
