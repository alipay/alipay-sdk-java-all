package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 获取webrtc临时token
 *
 * @author auto create
 * @since 1.0, 2026-12-11 17:13:05
 */
public class DatadigitalAicsDevinVoiceTokenQueryModel extends AlipayObject {

	private static final long serialVersionUID = 4596546656743832631L;

	/**
	 * 机器人code
	 */
	@ApiField("robot_code")
	private String robotCode;

	/**
	 * 租户code
	 */
	@ApiField("tenant_id")
	private String tenantId;

	public String getRobotCode() {
		return this.robotCode;
	}
	public void setRobotCode(String robotCode) {
		this.robotCode = robotCode;
	}

	public String getTenantId() {
		return this.tenantId;
	}
	public void setTenantId(String tenantId) {
		this.tenantId = tenantId;
	}

}
