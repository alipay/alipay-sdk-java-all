package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 物流直付通交易信息查询
 *
 * @author auto create
 * @since 1.0, 2026-11-25 13:36:05
 */
public class AlipayCommerceLogisticsZftTradeQueryModel extends AlipayObject {

	private static final long serialVersionUID = 1198351748194976714L;

	/**
	 * 平台分配的物流编码
	 */
	@ApiField("logistics_code")
	private String logisticsCode;

	/**
	 * 用户支付宝open_id
	 */
	@ApiField("open_id")
	private String openId;

	/**
	 * 支付宝产生的交易号
	 */
	@ApiField("trade_no")
	private String tradeNo;

	/**
	 * 用户支付宝uid
	 */
	@ApiField("user_id")
	private String userId;

	public String getLogisticsCode() {
		return this.logisticsCode;
	}
	public void setLogisticsCode(String logisticsCode) {
		this.logisticsCode = logisticsCode;
	}

	public String getOpenId() {
		return this.openId;
	}
	public void setOpenId(String openId) {
		this.openId = openId;
	}

	public String getTradeNo() {
		return this.tradeNo;
	}
	public void setTradeNo(String tradeNo) {
		this.tradeNo = tradeNo;
	}

	public String getUserId() {
		return this.userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}

}
