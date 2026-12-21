package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 渠道订单同步接口
 *
 * @author auto create
 * @since 1.0, 2026-12-15 13:08:06
 */
public class AlipayTradeSaasChannelorderSyncModel extends AlipayObject {

	private static final long serialVersionUID = 2584899386995597441L;

	/**
	 * 供应方生成的渠道订单号，必须与order_no对应。
	 */
	@ApiField("channel_order_no")
	private String channelOrderNo;

	/**
	 * event_type为TRADE_STATUS_SYNC且trade_status为TRADE_CLOSED时必填，与payment_info、refund_info互斥。仅表示未支付关闭。
	 */
	@ApiField("close_info")
	private SaasChannelOrderCloseInfo closeInfo;

	/**
	 * TRADE_STATUS_SYNC表示交易状态同步，须传trade_status及对应的payment_info或close_info；REFUND_UPDATED表示单笔退款结果同步，须传refund_info，不传trade_status、payment_info、close_info。
	 */
	@ApiField("event_type")
	private String eventType;

	/**
	 * SaaS订单号，必须与原制单请求一致。
	 */
	@ApiField("order_no")
	private String orderNo;

	/**
	 * event_type为TRADE_STATUS_SYNC且trade_status为TRADE_SUCCESS时必填，与close_info、refund_info互斥。
	 */
	@ApiField("payment_info")
	private SaasChannelOrderPaymentInfo paymentInfo;

	/**
	 * event_type为REFUND_UPDATED时必填，与trade_status、payment_info、close_info互斥。PLATFORM须传原refund_no；CHANNEL不传refund_no。
	 */
	@ApiField("refund_info")
	private SaasChannelOrderRefundInfo refundInfo;

	/**
	 * event_type为TRADE_STATUS_SYNC时必填。TRADE_SUCCESS表示支付成功，须传payment_info；TRADE_CLOSED表示未支付关闭，须传close_info。REFUND_UPDATED时不传。
	 */
	@ApiField("trade_status")
	private String tradeStatus;

	public String getChannelOrderNo() {
		return this.channelOrderNo;
	}
	public void setChannelOrderNo(String channelOrderNo) {
		this.channelOrderNo = channelOrderNo;
	}

	public SaasChannelOrderCloseInfo getCloseInfo() {
		return this.closeInfo;
	}
	public void setCloseInfo(SaasChannelOrderCloseInfo closeInfo) {
		this.closeInfo = closeInfo;
	}

	public String getEventType() {
		return this.eventType;
	}
	public void setEventType(String eventType) {
		this.eventType = eventType;
	}

	public String getOrderNo() {
		return this.orderNo;
	}
	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}

	public SaasChannelOrderPaymentInfo getPaymentInfo() {
		return this.paymentInfo;
	}
	public void setPaymentInfo(SaasChannelOrderPaymentInfo paymentInfo) {
		this.paymentInfo = paymentInfo;
	}

	public SaasChannelOrderRefundInfo getRefundInfo() {
		return this.refundInfo;
	}
	public void setRefundInfo(SaasChannelOrderRefundInfo refundInfo) {
		this.refundInfo = refundInfo;
	}

	public String getTradeStatus() {
		return this.tradeStatus;
	}
	public void setTradeStatus(String tradeStatus) {
		this.tradeStatus = tradeStatus;
	}

}
