package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * event_type为REFUND_UPDATED时必填，与trade_status、payment_info、close_info互斥。PLATFORM须传原refund_no；CHANNEL不传refund_no。
 *
 * @author auto create
 * @since 1.0, 2026-12-15 13:08:06
 */
public class SaasChannelOrderRefundInfo extends AlipayObject {

	private static final long serialVersionUID = 1467688537256581234L;

	/**
	 * 供应方生成的退款单号。同一笔退款重试时返回原单号。
	 */
	@ApiField("channel_refund_no")
	private String channelRefundNo;

	/**
	 * refund_status=SUCCESS时必返的实际退款成功时间。格式为yyyy-MM-dd HH:mm:ss，固定19字符，按北京时间（Asia/Shanghai）解释。
	 */
	@ApiField("gmt_refund_pay")
	private String gmtRefundPay;

	/**
	 * 本笔退款金额，人民币元字符串，最多两位小数。必须大于0且不超过原支付剩余可退金额。
	 */
	@ApiField("refund_amount")
	private String refundAmount;

	/**
	 * refund_source=PLATFORM时必返，返回原退款请求的refund_no；CHANNEL时可不传。
	 */
	@ApiField("refund_no")
	private String refundNo;

	/**
	 * PLATFORM表示由SaaSPay发起；CHANNEL表示渠道自主退款。
	 */
	@ApiField("refund_source")
	private String refundSource;

	/**
	 * PROCESSING表示退款已受理处理中；SUCCESS表示退款完成；FAILED表示明确退款失败。只有SUCCESS可视为退款成功。
	 */
	@ApiField("refund_status")
	private String refundStatus;

	public String getChannelRefundNo() {
		return this.channelRefundNo;
	}
	public void setChannelRefundNo(String channelRefundNo) {
		this.channelRefundNo = channelRefundNo;
	}

	public String getGmtRefundPay() {
		return this.gmtRefundPay;
	}
	public void setGmtRefundPay(String gmtRefundPay) {
		this.gmtRefundPay = gmtRefundPay;
	}

	public String getRefundAmount() {
		return this.refundAmount;
	}
	public void setRefundAmount(String refundAmount) {
		this.refundAmount = refundAmount;
	}

	public String getRefundNo() {
		return this.refundNo;
	}
	public void setRefundNo(String refundNo) {
		this.refundNo = refundNo;
	}

	public String getRefundSource() {
		return this.refundSource;
	}
	public void setRefundSource(String refundSource) {
		this.refundSource = refundSource;
	}

	public String getRefundStatus() {
		return this.refundStatus;
	}
	public void setRefundStatus(String refundStatus) {
		this.refundStatus = refundStatus;
	}

}
