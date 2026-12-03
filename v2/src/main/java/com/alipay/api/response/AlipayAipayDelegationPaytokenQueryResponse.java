package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.aipay.delegation.paytoken.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-17 19:47:59
 */
public class AlipayAipayDelegationPaytokenQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 5476215537133782615L;

	/** 
	 * Token绑定的外部业务订单号，由商户生成，须与申请Token时传入的biz_order_no一致。
	 */
	@ApiField("biz_order_no")
	private String bizOrderNo;

	/** 
	 * Token绑定的父委托任务唯一标识。
	 */
	@ApiField("delegation_id")
	private String delegationId;

	/** 
	 * Token允许的单笔支付金额上限，单位为人民币元，以十进制金额字符串返回。查询不修改金额上限或父委托额度。
	 */
	@ApiField("order_amount")
	private String orderAmount;

	/** 
	 * Token状态：NORMAL（正常）、CANCEL（已取消）、FINISH（已完成）。返回当前存储状态，不因到期派生新状态；有效期请结合valid_end_time判断。查询结果不保证后续支付成功。
	 */
	@ApiField("status")
	private String status;

	/** 
	 * Token有效截止时间，格式为yyyy-MM-dd HH:mm:ss，时区为北京时间（UTC+8）。是否过期应结合该时间判断；查询不会续期。
	 */
	@ApiField("valid_end_time")
	private String validEndTime;

	public void setBizOrderNo(String bizOrderNo) {
		this.bizOrderNo = bizOrderNo;
	}
	public String getBizOrderNo( ) {
		return this.bizOrderNo;
	}

	public void setDelegationId(String delegationId) {
		this.delegationId = delegationId;
	}
	public String getDelegationId( ) {
		return this.delegationId;
	}

	public void setOrderAmount(String orderAmount) {
		this.orderAmount = orderAmount;
	}
	public String getOrderAmount( ) {
		return this.orderAmount;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	public String getStatus( ) {
		return this.status;
	}

	public void setValidEndTime(String validEndTime) {
		this.validEndTime = validEndTime;
	}
	public String getValidEndTime( ) {
		return this.validEndTime;
	}

}
