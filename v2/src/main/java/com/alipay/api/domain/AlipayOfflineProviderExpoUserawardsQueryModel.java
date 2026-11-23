package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 用户奖品记录查询接口
 *
 * @author auto create
 * @since 1.0, 2026-11-11 18:38:00
 */
public class AlipayOfflineProviderExpoUserawardsQueryModel extends AlipayObject {

	private static final long serialVersionUID = 1883541112382291685L;

	/**
	 * 活动编码
	 */
	@ApiField("activity_code")
	private String activityCode;

	/**
	 * 用户openid
	 */
	@ApiField("open_id")
	private String openId;

	/**
	 * 方案配置编码
	 */
	@ApiField("solution_config_code")
	private String solutionConfigCode;

	/**
	 * 用户uid
	 */
	@ApiField("user_id")
	private String userId;

	public String getActivityCode() {
		return this.activityCode;
	}
	public void setActivityCode(String activityCode) {
		this.activityCode = activityCode;
	}

	public String getOpenId() {
		return this.openId;
	}
	public void setOpenId(String openId) {
		this.openId = openId;
	}

	public String getSolutionConfigCode() {
		return this.solutionConfigCode;
	}
	public void setSolutionConfigCode(String solutionConfigCode) {
		this.solutionConfigCode = solutionConfigCode;
	}

	public String getUserId() {
		return this.userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}

}
