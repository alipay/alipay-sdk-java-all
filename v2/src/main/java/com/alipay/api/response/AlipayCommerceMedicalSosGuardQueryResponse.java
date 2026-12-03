package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.medical.sos.guard.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-30 22:32:56
 */
public class AlipayCommerceMedicalSosGuardQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 7565269831465838798L;

	/** 
	 * true 表示已开启，`false` 表示未开启或已关闭。
	 */
	@ApiField("enabled")
	private Boolean enabled;

	/** 
	 * 最近一次成功开启守护的时间，采用 ISO 8601 格式并携带时区；无开启记录时为空
	 */
	@ApiField("enabled_at")
	private String enabledAt;

	public void setEnabled(Boolean enabled) {
		this.enabled = enabled;
	}
	public Boolean getEnabled( ) {
		return this.enabled;
	}

	public void setEnabledAt(String enabledAt) {
		this.enabledAt = enabledAt;
	}
	public String getEnabledAt( ) {
		return this.enabledAt;
	}

}
