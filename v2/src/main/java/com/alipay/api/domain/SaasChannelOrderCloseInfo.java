package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * event_type为TRADE_STATUS_SYNC且trade_status为TRADE_CLOSED时必填，与payment_info、refund_info互斥。仅表示未支付关闭。
 *
 * @author auto create
 * @since 1.0, 2026-12-15 13:08:06
 */
public class SaasChannelOrderCloseInfo extends AlipayObject {

	private static final long serialVersionUID = 3782269891436326715L;

	/**
	 * 渠道订单关闭原因，自由文本，有值时返回。
	 */
	@ApiField("close_reason")
	private String closeReason;

	/**
	 * 渠道确认未支付关闭的时间。格式为yyyy-MM-dd HH:mm:ss，固定19字符，按北京时间（Asia/Shanghai）解释。
	 */
	@ApiField("close_time")
	private String closeTime;

	public String getCloseReason() {
		return this.closeReason;
	}
	public void setCloseReason(String closeReason) {
		this.closeReason = closeReason;
	}

	public String getCloseTime() {
		return this.closeTime;
	}
	public void setCloseTime(String closeTime) {
		this.closeTime = closeTime;
	}

}
