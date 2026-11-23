package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 经纬度信息
 *
 * @author auto create
 * @since 1.0, 2026-11-12 11:28:03
 */
public class LbsVO extends AlipayObject {

	private static final long serialVersionUID = 5515894133575345265L;

	/**
	 * 纬度（单位：度，WGS84 坐标系，字符串形式）。
	 */
	@ApiField("lat")
	private String lat;

	/**
	 * 经度（单位：度，WGS84 坐标系，字符串形式）。
	 */
	@ApiField("lng")
	private String lng;

	public String getLat() {
		return this.lat;
	}
	public void setLat(String lat) {
		this.lat = lat;
	}

	public String getLng() {
		return this.lng;
	}
	public void setLng(String lng) {
		this.lng = lng;
	}

}
