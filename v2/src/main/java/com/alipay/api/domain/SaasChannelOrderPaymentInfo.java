package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * event_type为TRADE_STATUS_SYNC且trade_status为TRADE_SUCCESS时必填，与close_info、refund_info互斥。
 *
 * @author auto create
 * @since 1.0, 2026-12-15 13:08:06
 */
public class SaasChannelOrderPaymentInfo extends AlipayObject {

	private static final long serialVersionUID = 8514149375878669275L;

	/**
	 * 买家实际支付金额，人民币元字符串，最多两位小数。本期必须等于原订单总金额。
	 */
	@ApiField("buyer_pay_amount")
	private String buyerPayAmount;

	/**
	 * 商户实际收款金额，人民币元字符串，最多两位小数。本期必须等于买家实付金额及原订单总金额。
	 */
	@ApiField("receipt_amount")
	private String receiptAmount;

	/**
	 * 渠道确认支付成功的时间。格式为yyyy-MM-dd HH:mm:ss，固定19字符，按北京时间（Asia/Shanghai）解释。
	 */
	@ApiField("send_pay_date")
	private String sendPayDate;

	public String getBuyerPayAmount() {
		return this.buyerPayAmount;
	}
	public void setBuyerPayAmount(String buyerPayAmount) {
		this.buyerPayAmount = buyerPayAmount;
	}

	public String getReceiptAmount() {
		return this.receiptAmount;
	}
	public void setReceiptAmount(String receiptAmount) {
		this.receiptAmount = receiptAmount;
	}

	public String getSendPayDate() {
		return this.sendPayDate;
	}
	public void setSendPayDate(String sendPayDate) {
		this.sendPayDate = sendPayDate;
	}

}
