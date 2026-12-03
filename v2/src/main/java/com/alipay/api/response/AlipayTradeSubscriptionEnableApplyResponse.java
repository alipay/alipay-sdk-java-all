package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.trade.subscription.enable.apply response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-01 14:13:05
 */
public class AlipayTradeSubscriptionEnableApplyResponse extends AlipayResponse {

	private static final long serialVersionUID = 5123172321922443349L;

	/** 
	 * 状态为CLOSED时，返回该字段。
申请关闭时间，格式：yyyy-MM-dd HH:mm:ss
	 */
	@ApiField("apply_close_time")
	private String applyCloseTime;

	/** 
	 * 链接过期时间   该时间标记当前链接允许被二级商户确认的截止时间。二级商户确认后，审核时间则不受该截止时间的限制。格式：yyyy-MM-dd HH:mm:ss
	 */
	@ApiField("apply_expire_time")
	private String applyExpireTime;

	/** 
	 * 状态为SUCCESS或FAILED时，返回该字段。
申请完成时间，格式：yyyy-MM-dd HH:mm:ss
	 */
	@ApiField("apply_finish_time")
	private String applyFinishTime;

	/** 
	 * 支付宝生成的申请 ID
	 */
	@ApiField("apply_id")
	private String applyId;

	/** 
	 * 申请状态
	 */
	@ApiField("apply_status")
	private String applyStatus;

	/** 
	 * 申请创建时间，格式：yyyy-MM-dd HH:mm:ss
	 */
	@ApiField("apply_time")
	private String applyTime;

	/** 
	 * 开通申请地址
	 */
	@ApiField("apply_url")
	private String applyUrl;

	/** 
	 * 审核失败原因
	 */
	@ApiField("reject_reason")
	private String rejectReason;

	public void setApplyCloseTime(String applyCloseTime) {
		this.applyCloseTime = applyCloseTime;
	}
	public String getApplyCloseTime( ) {
		return this.applyCloseTime;
	}

	public void setApplyExpireTime(String applyExpireTime) {
		this.applyExpireTime = applyExpireTime;
	}
	public String getApplyExpireTime( ) {
		return this.applyExpireTime;
	}

	public void setApplyFinishTime(String applyFinishTime) {
		this.applyFinishTime = applyFinishTime;
	}
	public String getApplyFinishTime( ) {
		return this.applyFinishTime;
	}

	public void setApplyId(String applyId) {
		this.applyId = applyId;
	}
	public String getApplyId( ) {
		return this.applyId;
	}

	public void setApplyStatus(String applyStatus) {
		this.applyStatus = applyStatus;
	}
	public String getApplyStatus( ) {
		return this.applyStatus;
	}

	public void setApplyTime(String applyTime) {
		this.applyTime = applyTime;
	}
	public String getApplyTime( ) {
		return this.applyTime;
	}

	public void setApplyUrl(String applyUrl) {
		this.applyUrl = applyUrl;
	}
	public String getApplyUrl( ) {
		return this.applyUrl;
	}

	public void setRejectReason(String rejectReason) {
		this.rejectReason = rejectReason;
	}
	public String getRejectReason( ) {
		return this.rejectReason;
	}

}
