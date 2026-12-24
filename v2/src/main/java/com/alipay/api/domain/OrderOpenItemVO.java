package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-12-17 15:44:50
 */
public class OrderOpenItemVO extends AlipayObject {

	private static final long serialVersionUID = 6687376628697345878L;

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
	 * 取消时间，格式：yyyy-MM-dd HH:mm:ss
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
	 * 商户联系方式，明文
	 */
	@ApiField("merchant_contact")
	private String merchantContact;

	/**
	 * 商家订单号
	 */
	@ApiField("merchant_order_no")
	private String merchantOrderNo;

	/**
	 * 业务订单号
	 */
	@ApiField("order_no")
	private String orderNo;

	/**
	 * 订单状态：PENDING_VERIFY待核销、COMPLETED已完成、REFUNDING退款中、REFUND_SUCCESS退款成功
	 */
	@ApiField("order_status")
	private String orderStatus;

	/**
	 * 实付金额(元)，2位小数
	 */
	@ApiField("pay_amount_yuan")
	private String payAmountYuan;

	/**
	 * 支付方式
	 */
	@ApiField("pay_way")
	private String payWay;

	/**
	 * 退款信息，有退款时返回，无退款为null
	 */
	@ApiField("refund_info")
	private OrderOpenRefundVO refundInfo;

	/**
	 * 退款状态：REFUND_PENDING_CONFIRM退款待确认、REFUND_REVOKE退款撤销、REFUND_REJECTED退款拒绝、REFUNDING退款中、REFUND_SUCCESS退款成功、REFUND_FAIL退款失败；无退款为null
	 */
	@ApiField("refund_status")
	private String refundStatus;

	/**
	 * 支付宝订单号
	 */
	@ApiField("trade_no")
	private String tradeNo;

	/**
	 * 核销人
	 */
	@ApiField("verify_op_name")
	private String verifyOpName;

	public String getApplicableShopName() {
		return this.applicableShopName;
	}
	public void setApplicableShopName(String applicableShopName) {
		this.applicableShopName = applicableShopName;
	}

	public String getCourseInfo() {
		return this.courseInfo;
	}
	public void setCourseInfo(String courseInfo) {
		this.courseInfo = courseInfo;
	}

	public String getCourseType() {
		return this.courseType;
	}
	public void setCourseType(String courseType) {
		this.courseType = courseType;
	}

	public String getGmtCancel() {
		return this.gmtCancel;
	}
	public void setGmtCancel(String gmtCancel) {
		this.gmtCancel = gmtCancel;
	}

	public String getGmtExpire() {
		return this.gmtExpire;
	}
	public void setGmtExpire(String gmtExpire) {
		this.gmtExpire = gmtExpire;
	}

	public String getGmtOrderCreate() {
		return this.gmtOrderCreate;
	}
	public void setGmtOrderCreate(String gmtOrderCreate) {
		this.gmtOrderCreate = gmtOrderCreate;
	}

	public String getGmtPay() {
		return this.gmtPay;
	}
	public void setGmtPay(String gmtPay) {
		this.gmtPay = gmtPay;
	}

	public String getGmtRefund() {
		return this.gmtRefund;
	}
	public void setGmtRefund(String gmtRefund) {
		this.gmtRefund = gmtRefund;
	}

	public String getGmtVerify() {
		return this.gmtVerify;
	}
	public void setGmtVerify(String gmtVerify) {
		this.gmtVerify = gmtVerify;
	}

	public String getMerchantContact() {
		return this.merchantContact;
	}
	public void setMerchantContact(String merchantContact) {
		this.merchantContact = merchantContact;
	}

	public String getMerchantOrderNo() {
		return this.merchantOrderNo;
	}
	public void setMerchantOrderNo(String merchantOrderNo) {
		this.merchantOrderNo = merchantOrderNo;
	}

	public String getOrderNo() {
		return this.orderNo;
	}
	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}

	public String getOrderStatus() {
		return this.orderStatus;
	}
	public void setOrderStatus(String orderStatus) {
		this.orderStatus = orderStatus;
	}

	public String getPayAmountYuan() {
		return this.payAmountYuan;
	}
	public void setPayAmountYuan(String payAmountYuan) {
		this.payAmountYuan = payAmountYuan;
	}

	public String getPayWay() {
		return this.payWay;
	}
	public void setPayWay(String payWay) {
		this.payWay = payWay;
	}

	public OrderOpenRefundVO getRefundInfo() {
		return this.refundInfo;
	}
	public void setRefundInfo(OrderOpenRefundVO refundInfo) {
		this.refundInfo = refundInfo;
	}

	public String getRefundStatus() {
		return this.refundStatus;
	}
	public void setRefundStatus(String refundStatus) {
		this.refundStatus = refundStatus;
	}

	public String getTradeNo() {
		return this.tradeNo;
	}
	public void setTradeNo(String tradeNo) {
		this.tradeNo = tradeNo;
	}

	public String getVerifyOpName() {
		return this.verifyOpName;
	}
	public void setVerifyOpName(String verifyOpName) {
		this.verifyOpName = verifyOpName;
	}

}
