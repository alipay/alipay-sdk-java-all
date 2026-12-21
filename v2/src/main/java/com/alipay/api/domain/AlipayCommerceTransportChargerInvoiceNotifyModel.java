package com.alipay.api.domain;

import java.util.Date;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 公共充电发票结果通知
 *
 * @author auto create
 * @since 1.0, 2026-12-17 13:48:04
 */
public class AlipayCommerceTransportChargerInvoiceNotifyModel extends AlipayObject {

	private static final long serialVersionUID = 4423371172482831594L;

	/**
	 * 失败原因，result=FAIL 时必填
	 */
	@ApiField("fail_reason")
	private String failReason;

	/**
	 * 发票文件下载地址，result=SUCCESS 时必填
	 */
	@ApiField("file_url")
	private String fileUrl;

	/**
	 * 发票金额，以商户侧订单金额为准，单位元，两位小数
	 */
	@ApiField("invoice_amount")
	private String invoiceAmount;

	/**
	 * 增值税发票代码
	 */
	@ApiField("invoice_code")
	private String invoiceCode;

	/**
	 * 发票开具日期
	 */
	@ApiField("invoice_date")
	private Date invoiceDate;

	/**
	 * 增值税发票号码，该字段与invoice_code构成一张发票的唯一标识，result=SUCCESS 时必填
	 */
	@ApiField("invoice_no")
	private String invoiceNo;

	/**
	 * 开票类型：BLUE_INVOICE-正向开票（蓝票） / RED_INVOICE-红冲（红票）。红冲结果通知时，invoice_no/invoice_code 为被冲原发票信息
	 */
	@ApiField("invoice_type")
	private String invoiceType;

	/**
	 * 用户开放平台ID（openId）
	 */
	@ApiField("open_id")
	private String openId;

	/**
	 * 支付宝侧发票单据号
	 */
	@ApiField("order_no")
	private String orderNo;

	/**
	 * 商户侧发票单据号
	 */
	@ApiField("out_order_no")
	private String outOrderNo;

	/**
	 * 开票处理结果：SUCCESS-开票成功；FAIL-开票失败
	 */
	@ApiField("result")
	private String result;

	/**
	 * 支付宝用户ID
	 */
	@ApiField("user_id")
	private String userId;

	public String getFailReason() {
		return this.failReason;
	}
	public void setFailReason(String failReason) {
		this.failReason = failReason;
	}

	public String getFileUrl() {
		return this.fileUrl;
	}
	public void setFileUrl(String fileUrl) {
		this.fileUrl = fileUrl;
	}

	public String getInvoiceAmount() {
		return this.invoiceAmount;
	}
	public void setInvoiceAmount(String invoiceAmount) {
		this.invoiceAmount = invoiceAmount;
	}

	public String getInvoiceCode() {
		return this.invoiceCode;
	}
	public void setInvoiceCode(String invoiceCode) {
		this.invoiceCode = invoiceCode;
	}

	public Date getInvoiceDate() {
		return this.invoiceDate;
	}
	public void setInvoiceDate(Date invoiceDate) {
		this.invoiceDate = invoiceDate;
	}

	public String getInvoiceNo() {
		return this.invoiceNo;
	}
	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public String getInvoiceType() {
		return this.invoiceType;
	}
	public void setInvoiceType(String invoiceType) {
		this.invoiceType = invoiceType;
	}

	public String getOpenId() {
		return this.openId;
	}
	public void setOpenId(String openId) {
		this.openId = openId;
	}

	public String getOrderNo() {
		return this.orderNo;
	}
	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}

	public String getOutOrderNo() {
		return this.outOrderNo;
	}
	public void setOutOrderNo(String outOrderNo) {
		this.outOrderNo = outOrderNo;
	}

	public String getResult() {
		return this.result;
	}
	public void setResult(String result) {
		this.result = result;
	}

	public String getUserId() {
		return this.userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}

}
