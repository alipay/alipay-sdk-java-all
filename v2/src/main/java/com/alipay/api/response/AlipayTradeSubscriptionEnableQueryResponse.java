package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.domain.OperateObject;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.trade.subscription.enable.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-01 20:07:58
 */
public class AlipayTradeSubscriptionEnableQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 5387444256392932275L;

	/** 
	 * 状态为CLOSED时，返回该字段。 申请关闭时间，格式：yyyy-MM-dd HH:mm:ss
	 */
	@ApiField("apply_close_time")
	private String applyCloseTime;

	/** 
	 * 链接过期时间   该时间标记当前链接允许被二级商户确认的截止时间。二级商户确认后，审核时间则不受该截止时间的限制。
	 */
	@ApiField("apply_expire_time")
	private String applyExpireTime;

	/** 
	 * 状态为SUCCESS或FAILED时，返回该字段。 申请完成时间，格式：yyyy-MM-dd HH:mm:ss
	 */
	@ApiField("apply_finish_time")
	private String applyFinishTime;

	/** 
	 * 开通申请接口返回的申请 ID。与out_request_no二选一。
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
	 * 操作对象
	 */
	@ApiField("operate_object")
	private OperateObject operateObject;

	/** 
	 * 操作类型：SUBSCRIPTION_OPEN
	 */
	@ApiField("operate_type")
	private String operateType;

	/** 
	 * 申请的业务单号
	 */
	@ApiField("out_request_no")
	private String outRequestNo;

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

	public void setOperateObject(OperateObject operateObject) {
		this.operateObject = operateObject;
	}
	public OperateObject getOperateObject( ) {
		return this.operateObject;
	}

	public void setOperateType(String operateType) {
		this.operateType = operateType;
	}
	public String getOperateType( ) {
		return this.operateType;
	}

	public void setOutRequestNo(String outRequestNo) {
		this.outRequestNo = outRequestNo;
	}
	public String getOutRequestNo( ) {
		return this.outRequestNo;
	}

	public void setRejectReason(String rejectReason) {
		this.rejectReason = rejectReason;
	}
	public String getRejectReason( ) {
		return this.rejectReason;
	}

}
