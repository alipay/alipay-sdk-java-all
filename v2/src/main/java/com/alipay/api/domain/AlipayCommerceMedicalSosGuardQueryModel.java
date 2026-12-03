package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 查询设备SOS紧急守护状态
 *
 * @author auto create
 * @since 1.0, 2026-11-30 22:32:56
 */
public class AlipayCommerceMedicalSosGuardQueryModel extends AlipayObject {

	private static final long serialVersionUID = 2555833825973776753L;

	/**
	 * 当前厂商应用下的用户授权标识 aqOpenId
	 */
	@ApiField("aq_user_id")
	private String aqUserId;

	/**
	 * 与设备绑定时使用的设备标识一致
	 */
	@ApiField("device_id")
	private String deviceId;

	public String getAqUserId() {
		return this.aqUserId;
	}
	public void setAqUserId(String aqUserId) {
		this.aqUserId = aqUserId;
	}

	public String getDeviceId() {
		return this.deviceId;
	}
	public void setDeviceId(String deviceId) {
		this.deviceId = deviceId;
	}

}
