package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 服务者定位
 *
 * @author auto create
 * @since 1.0, 2026-11-18 18:02:57
 */
public class LocationInfoDTO extends AlipayObject {

	private static final long serialVersionUID = 3478891846512554926L;

	/**
	 * 纬度
	 */
	@ApiField("latitude")
	private String latitude;

	/**
	 * 经度
	 */
	@ApiField("longitude")
	private String longitude;

	/**
	 * 上报时间
	 */
	@ApiField("up_time")
	private String upTime;

	public String getLatitude() {
		return this.latitude;
	}
	public void setLatitude(String latitude) {
		this.latitude = latitude;
	}

	public String getLongitude() {
		return this.longitude;
	}
	public void setLongitude(String longitude) {
		this.longitude = longitude;
	}

	public String getUpTime() {
		return this.upTime;
	}
	public void setUpTime(String upTime) {
		this.upTime = upTime;
	}

}
