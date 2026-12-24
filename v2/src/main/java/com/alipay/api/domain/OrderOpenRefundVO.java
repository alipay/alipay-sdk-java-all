package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 退款信息，有退款时返回，无退款为null
 *
 * @author auto create
 * @since 1.0, 2026-12-17 15:44:50
 */
public class OrderOpenRefundVO extends AlipayObject {

	private static final long serialVersionUID = 2147663651471116514L;

	/**
	 * 退款发起时间，格式：yyyy-MM-dd HH:mm:ss
	 */
	@ApiField("gmt_refund_create")
	private String gmtRefundCreate;

	/**
	 * 退款处理时间，格式：yyyy-MM-dd HH:mm:ss
	 */
	@ApiField("gmt_refund_process")
	private String gmtRefundProcess;

	/**
	 * 退款金额(元)，2位小数
	 */
	@ApiField("refund_amt_yuan")
	private String refundAmtYuan;

	/**
	 * 退款单号
	 */
	@ApiField("refund_no")
	private String refundNo;

	public String getGmtRefundCreate() {
		return this.gmtRefundCreate;
	}
	public void setGmtRefundCreate(String gmtRefundCreate) {
		this.gmtRefundCreate = gmtRefundCreate;
	}

	public String getGmtRefundProcess() {
		return this.gmtRefundProcess;
	}
	public void setGmtRefundProcess(String gmtRefundProcess) {
		this.gmtRefundProcess = gmtRefundProcess;
	}

	public String getRefundAmtYuan() {
		return this.refundAmtYuan;
	}
	public void setRefundAmtYuan(String refundAmtYuan) {
		this.refundAmtYuan = refundAmtYuan;
	}

	public String getRefundNo() {
		return this.refundNo;
	}
	public void setRefundNo(String refundNo) {
		this.refundNo = refundNo;
	}

}
