package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * AI付_客户端进程信息上报
 *
 * @author auto create
 * @since 1.0, 2026-11-03 19:52:58
 */
public class AlipaySecurityAipayProcessUploadModel extends AlipayObject {

	private static final long serialVersionUID = 3813887136947856413L;

	/**
	 * 设备身份凭证，在预热、领取成功时获取
	 */
	@ApiField("device_token")
	private String deviceToken;

	/**
	 * 以json字符串的格式的数据上报
	 */
	@ApiField("report_data")
	private String reportData;

	public String getDeviceToken() {
		return this.deviceToken;
	}
	public void setDeviceToken(String deviceToken) {
		this.deviceToken = deviceToken;
	}

	public String getReportData() {
		return this.reportData;
	}
	public void setReportData(String reportData) {
		this.reportData = reportData;
	}

}
