package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 失败明细
 *
 * @author auto create
 * @since 1.0, 2026-11-04 10:54:13
 */
public class WhiteListFailDetail extends AlipayObject {

	private static final long serialVersionUID = 8674845994655845873L;

	/**
	 * 设备SN
	 */
	@ApiField("device_sn")
	private String deviceSn;

	/**
	 * 失败原因描述
	 */
	@ApiField("fail_msg")
	private String failMsg;

	public String getDeviceSn() {
		return this.deviceSn;
	}
	public void setDeviceSn(String deviceSn) {
		this.deviceSn = deviceSn;
	}

	public String getFailMsg() {
		return this.failMsg;
	}
	public void setFailMsg(String failMsg) {
		this.failMsg = failMsg;
	}

}
