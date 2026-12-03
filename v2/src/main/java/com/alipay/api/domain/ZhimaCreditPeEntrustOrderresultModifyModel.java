package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 同步订单数据
 *
 * @author auto create
 * @since 1.0, 2026-11-27 13:18:02
 */
public class ZhimaCreditPeEntrustOrderresultModifyModel extends AlipayObject {

	private static final long serialVersionUID = 8394466726878815221L;

	/**
	 * 芝麻订单号
	 */
	@ApiField("credit_biz_order_id")
	private String creditBizOrderId;

	/**
	 * 业务发生时间，格式yyyy-MM-dd HH:mm:ss
	 */
	@ApiField("occurred_at")
	private String occurredAt;

	/**
	 * 本次实际支付金额，单位为人民币元，以两位小数的字符串传输，例如 `"18.60"`。
	 */
	@ApiField("pay_amount")
	private String payAmount;

	/**
	 * 支付渠道方式,支付宝传 `ALIPAY`，微信传 `WECHAT`
	 */
	@ApiField("pay_channel")
	private String payChannel;

	/**
	 * 上报结果
	 */
	@ApiField("result_type")
	private String resultType;

	public String getCreditBizOrderId() {
		return this.creditBizOrderId;
	}
	public void setCreditBizOrderId(String creditBizOrderId) {
		this.creditBizOrderId = creditBizOrderId;
	}

	public String getOccurredAt() {
		return this.occurredAt;
	}
	public void setOccurredAt(String occurredAt) {
		this.occurredAt = occurredAt;
	}

	public String getPayAmount() {
		return this.payAmount;
	}
	public void setPayAmount(String payAmount) {
		this.payAmount = payAmount;
	}

	public String getPayChannel() {
		return this.payChannel;
	}
	public void setPayChannel(String payChannel) {
		this.payChannel = payChannel;
	}

	public String getResultType() {
		return this.resultType;
	}
	public void setResultType(String resultType) {
		this.resultType = resultType;
	}

}
