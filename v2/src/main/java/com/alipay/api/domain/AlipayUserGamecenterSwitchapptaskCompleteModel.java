package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 支付宝小游戏换端任务完成回调接口
 *
 * @author auto create
 * @since 1.0, 2026-11-04 10:25:41
 */
public class AlipayUserGamecenterSwitchapptaskCompleteModel extends AlipayObject {

	private static final long serialVersionUID = 1825249932579541293L;

	/**
	 * 支付宝通过跳转链接传递的活动标识，用于定位用户参与的换端活动。合作方原样回传，无默认值。
	 */
	@ApiField("activity_id")
	private String activityId;

	/**
	 * 支付宝通过跳转链接传递的任务标识，用于定位用户完成的换端任务。合作方原样回传，无默认值。
	 */
	@ApiField("task_id")
	private String taskId;

	/**
	 * 支付宝生成并通过跳转链接传递给合作方的用户令牌，用于识别本次换端任务对应的用户。合作方在任务完成后原样回传，无默认值。
	 */
	@ApiField("user_token")
	private String userToken;

	public String getActivityId() {
		return this.activityId;
	}
	public void setActivityId(String activityId) {
		this.activityId = activityId;
	}

	public String getTaskId() {
		return this.taskId;
	}
	public void setTaskId(String taskId) {
		this.taskId = taskId;
	}

	public String getUserToken() {
		return this.userToken;
	}
	public void setUserToken(String userToken) {
		this.userToken = userToken;
	}

}
