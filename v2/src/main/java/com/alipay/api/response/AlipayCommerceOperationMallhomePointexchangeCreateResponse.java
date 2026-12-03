package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.operation.mallhome.pointexchange.create response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-23 13:57:59
 */
public class AlipayCommerceOperationMallhomePointexchangeCreateResponse extends AlipayResponse {

	private static final long serialVersionUID = 6855929821372533268L;

	/** 
	 * SUCCESS发奖成功；FAILED确定失败；PROCESSING待确认。PROCESSING应继续查询原单，不得换单补发。
	 */
	@ApiField("award_status")
	private String awardStatus;

	/** 
	 * 兑换单号，查询时原样回传；未受理时可能为空。
	 */
	@ApiField("exchange_order_id")
	private String exchangeOrderId;

	/** 
	 * 商户原单号。
	 */
	@ApiField("out_biz_no")
	private String outBizNo;

	/** 
	 * 固定UNKNOWN；本接口不处理商户积分，不代表商户扣分或退分结果。
	 */
	@ApiField("points_status")
	private String pointsStatus;

	/** 
	 * 实际兑换的奖品PZ ID；未受理时可能为空。
	 */
	@ApiField("prize_id")
	private String prizeId;

	/** 
	 * 本次请求追踪标识，用于日志定位。
	 */
	@ApiField("request_id")
	private String requestId;

	/** 
	 * 是否允许继续查询原单；不表示允许重新发奖或更换商户原单号。
	 */
	@ApiField("retryable")
	private Boolean retryable;

	public void setAwardStatus(String awardStatus) {
		this.awardStatus = awardStatus;
	}
	public String getAwardStatus( ) {
		return this.awardStatus;
	}

	public void setExchangeOrderId(String exchangeOrderId) {
		this.exchangeOrderId = exchangeOrderId;
	}
	public String getExchangeOrderId( ) {
		return this.exchangeOrderId;
	}

	public void setOutBizNo(String outBizNo) {
		this.outBizNo = outBizNo;
	}
	public String getOutBizNo( ) {
		return this.outBizNo;
	}

	public void setPointsStatus(String pointsStatus) {
		this.pointsStatus = pointsStatus;
	}
	public String getPointsStatus( ) {
		return this.pointsStatus;
	}

	public void setPrizeId(String prizeId) {
		this.prizeId = prizeId;
	}
	public String getPrizeId( ) {
		return this.prizeId;
	}

	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}
	public String getRequestId( ) {
		return this.requestId;
	}

	public void setRetryable(Boolean retryable) {
		this.retryable = retryable;
	}
	public Boolean getRetryable( ) {
		return this.retryable;
	}

}
