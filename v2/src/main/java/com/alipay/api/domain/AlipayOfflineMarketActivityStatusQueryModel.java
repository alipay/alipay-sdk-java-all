package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 商家活动发布状态查询
 *
 * @author auto create
 * @since 1.0, 2026-12-22 11:48:06
 */
public class AlipayOfflineMarketActivityStatusQueryModel extends AlipayObject {

	private static final long serialVersionUID = 1863564916396831396L;

	/**
	 * 活动批次ID
	 */
	@ApiField("activity_batch_id")
	private String activityBatchId;

	/**
	 * 商家侧活动 ID
	 */
	@ApiField("merchant_activity_id")
	private String merchantActivityId;

	public String getActivityBatchId() {
		return this.activityBatchId;
	}
	public void setActivityBatchId(String activityBatchId) {
		this.activityBatchId = activityBatchId;
	}

	public String getMerchantActivityId() {
		return this.merchantActivityId;
	}
	public void setMerchantActivityId(String merchantActivityId) {
		this.merchantActivityId = merchantActivityId;
	}

}
