package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 服务推荐乘车记录
 *
 * @author auto create
 * @since 1.0, 2026-11-03 11:34:14
 */
public class TransportServiceRecommendTravelLog extends AlipayObject {

	private static final long serialVersionUID = 2579499762472665319L;

	/**
	 * 乘车金额，单位元
	 */
	@ApiField("amount")
	private String amount;

	/**
	 * 乘车时间
	 */
	@ApiField("biz_time")
	private String bizTime;

	/**
	 * 出行类型：0-消费，1-公交，2-地铁进站，3-地铁出站，4-公交上车，5-公交下车。
	 */
	@ApiField("biz_type")
	private String bizType;

	/**
	 * 行程记录ID
	 */
	@ApiField("log_id")
	private String logId;

	public String getAmount() {
		return this.amount;
	}
	public void setAmount(String amount) {
		this.amount = amount;
	}

	public String getBizTime() {
		return this.bizTime;
	}
	public void setBizTime(String bizTime) {
		this.bizTime = bizTime;
	}

	public String getBizType() {
		return this.bizType;
	}
	public void setBizType(String bizType) {
		this.bizType = bizType;
	}

	public String getLogId() {
		return this.logId;
	}
	public void setLogId(String logId) {
		this.logId = logId;
	}

}
