package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.offline.market.activity.status.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-22 11:48:06
 */
public class AlipayOfflineMarketActivityStatusQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 4626324164692473786L;

	/** 
	 * 活动批次 ID
	 */
	@ApiField("activity_batch_id")
	private String activityBatchId;

	/** 
	 * SAVED、
IN_APPROVAL、APPROVAL_SUCCESS、
APPROVAL_FAIL、
SUBMITTED、
IN_PROGRESS、ONLINE_FAIL	、
ONLINE、
PARTIALLY_ONLINE、
ROLLED_BACK、
OFFLINE、
OFFLINE_IN_PROGRESS、
OFFLINE_FAIL	、
PARTIALLY_OFFLINE
	 */
	@ApiField("config_status")
	private String configStatus;

	/** 
	 * 状态中文名称
	 */
	@ApiField("config_status_name")
	private String configStatusName;

	/** 
	 * 商家侧活动 ID
	 */
	@ApiField("merchant_activity_id")
	private String merchantActivityId;

	/** 
	 * 是否关联配置任务
	 */
	@ApiField("task_bound")
	private Boolean taskBound;

	public void setActivityBatchId(String activityBatchId) {
		this.activityBatchId = activityBatchId;
	}
	public String getActivityBatchId( ) {
		return this.activityBatchId;
	}

	public void setConfigStatus(String configStatus) {
		this.configStatus = configStatus;
	}
	public String getConfigStatus( ) {
		return this.configStatus;
	}

	public void setConfigStatusName(String configStatusName) {
		this.configStatusName = configStatusName;
	}
	public String getConfigStatusName( ) {
		return this.configStatusName;
	}

	public void setMerchantActivityId(String merchantActivityId) {
		this.merchantActivityId = merchantActivityId;
	}
	public String getMerchantActivityId( ) {
		return this.merchantActivityId;
	}

	public void setTaskBound(Boolean taskBound) {
		this.taskBound = taskBound;
	}
	public Boolean getTaskBound( ) {
		return this.taskBound;
	}

}
