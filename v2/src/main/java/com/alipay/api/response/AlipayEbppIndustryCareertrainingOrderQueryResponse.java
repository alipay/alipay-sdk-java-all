package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.ebpp.industry.careertraining.order.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-17 15:48:04
 */
public class AlipayEbppIndustryCareertrainingOrderQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 8641182224237996664L;

	/** 
	 * 订单金额(元)，2位小数
	 */
	@ApiField("amount_yuan")
	private String amountYuan;

	/** 
	 * 适用门店
	 */
	@ApiField("applicable_shop_name")
	private String applicableShopName;

	/** 
	 * 课程信息文本
	 */
	@ApiField("course_info")
	private String courseInfo;

	/** 
	 * 课程类型：线下课、实训课、视频课、在线直播课、测评服务、学习资料；取 courseContainer JSON 首个内容类型的中文枚举
	 */
	@ApiField("course_type")
	private String courseType;

	/** 
	 * 取消时间，格式：yyyy-MM-dd HH:mm:ss，无值返回null
	 */
	@ApiField("gmt_cancel")
	private String gmtCancel;

	/** 
	 * 过期时间，格式：yyyy-MM-dd HH:mm:ss
	 */
	@ApiField("gmt_expire")
	private String gmtExpire;

	/** 
	 * 下单时间，格式：yyyy-MM-dd HH:mm:ss
	 */
	@ApiField("gmt_order_create")
	private String gmtOrderCreate;

	/** 
	 * 支付时间，格式：yyyy-MM-dd HH:mm:ss
	 */
	@ApiField("gmt_pay")
	private String gmtPay;

	/** 
	 * 退款时间，格式：yyyy-MM-dd HH:mm:ss
	 */
	@ApiField("gmt_refund")
	private String gmtRefund;

	/** 
	 * 核销时间，格式：yyyy-MM-dd HH:mm:ss
	 */
	@ApiField("gmt_verify")
	private String gmtVerify;

	/** 
	 * 商家订单号，预留字段，当前为null
	 */
	@ApiField("merchant_order_no")
	private String merchantOrderNo;

	/** 
	 * 业务订单号
	 */
	@ApiField("order_no")
	private String orderNo;

	/** 
	 * 订单状态：PENDING_PAY待支付、PENDING_VERIFY待核销、COMPLETED已完成、REFUNDING退款中、REFUND_SUCCESS退款成功、CANCELLED订单取消
	 */
	@ApiField("order_status")
	private String orderStatus;

	/** 
	 * 实付金额(元)，2位小数
	 */
	@ApiField("pay_amount_yuan")
	private String payAmountYuan;

	/** 
	 * 支付宝订单号
	 */
	@ApiField("trade_no")
	private String tradeNo;

	/** 
	 * 客户联系方式，明文
	 */
	@ApiField("user_phone_no")
	private String userPhoneNo;

	/** 
	 * 核销人
	 */
	@ApiField("verify_op_name")
	private String verifyOpName;

	/** 
	 * 核销门店
	 */
	@ApiField("verify_shop_name")
	private String verifyShopName;

	public void setAmountYuan(String amountYuan) {
		this.amountYuan = amountYuan;
	}
	public String getAmountYuan( ) {
		return this.amountYuan;
	}

	public void setApplicableShopName(String applicableShopName) {
		this.applicableShopName = applicableShopName;
	}
	public String getApplicableShopName( ) {
		return this.applicableShopName;
	}

	public void setCourseInfo(String courseInfo) {
		this.courseInfo = courseInfo;
	}
	public String getCourseInfo( ) {
		return this.courseInfo;
	}

	public void setCourseType(String courseType) {
		this.courseType = courseType;
	}
	public String getCourseType( ) {
		return this.courseType;
	}

	public void setGmtCancel(String gmtCancel) {
		this.gmtCancel = gmtCancel;
	}
	public String getGmtCancel( ) {
		return this.gmtCancel;
	}

	public void setGmtExpire(String gmtExpire) {
		this.gmtExpire = gmtExpire;
	}
	public String getGmtExpire( ) {
		return this.gmtExpire;
	}

	public void setGmtOrderCreate(String gmtOrderCreate) {
		this.gmtOrderCreate = gmtOrderCreate;
	}
	public String getGmtOrderCreate( ) {
		return this.gmtOrderCreate;
	}

	public void setGmtPay(String gmtPay) {
		this.gmtPay = gmtPay;
	}
	public String getGmtPay( ) {
		return this.gmtPay;
	}

	public void setGmtRefund(String gmtRefund) {
		this.gmtRefund = gmtRefund;
	}
	public String getGmtRefund( ) {
		return this.gmtRefund;
	}

	public void setGmtVerify(String gmtVerify) {
		this.gmtVerify = gmtVerify;
	}
	public String getGmtVerify( ) {
		return this.gmtVerify;
	}

	public void setMerchantOrderNo(String merchantOrderNo) {
		this.merchantOrderNo = merchantOrderNo;
	}
	public String getMerchantOrderNo( ) {
		return this.merchantOrderNo;
	}

	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}
	public String getOrderNo( ) {
		return this.orderNo;
	}

	public void setOrderStatus(String orderStatus) {
		this.orderStatus = orderStatus;
	}
	public String getOrderStatus( ) {
		return this.orderStatus;
	}

	public void setPayAmountYuan(String payAmountYuan) {
		this.payAmountYuan = payAmountYuan;
	}
	public String getPayAmountYuan( ) {
		return this.payAmountYuan;
	}

	public void setTradeNo(String tradeNo) {
		this.tradeNo = tradeNo;
	}
	public String getTradeNo( ) {
		return this.tradeNo;
	}

	public void setUserPhoneNo(String userPhoneNo) {
		this.userPhoneNo = userPhoneNo;
	}
	public String getUserPhoneNo( ) {
		return this.userPhoneNo;
	}

	public void setVerifyOpName(String verifyOpName) {
		this.verifyOpName = verifyOpName;
	}
	public String getVerifyOpName( ) {
		return this.verifyOpName;
	}

	public void setVerifyShopName(String verifyShopName) {
		this.verifyShopName = verifyShopName;
	}
	public String getVerifyShopName( ) {
		return this.verifyShopName;
	}

}
