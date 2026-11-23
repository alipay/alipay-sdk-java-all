package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 解约进度节点（action=TERMINATE_PROGRESS 时必传）
 *
 * @author auto create
 * @since 1.0, 2026-11-22 12:32:57
 */
public class HomedoctorTerminateProgressInfoDTO extends AlipayObject {

	private static final long serialVersionUID = 2444999162443699474L;

	/**
	 * 拒绝原因（status=REJECTED 必传）
	 */
	@ApiField("reject_reason")
	private String rejectReason;

	/**
	 * 解约时间（status=TERMINATED 必传，GMT+8）
	 */
	@ApiField("terminate_time")
	private String terminateTime;

	public String getRejectReason() {
		return this.rejectReason;
	}
	public void setRejectReason(String rejectReason) {
		this.rejectReason = rejectReason;
	}

	public String getTerminateTime() {
		return this.terminateTime;
	}
	public void setTerminateTime(String terminateTime) {
		this.terminateTime = terminateTime;
	}

}
