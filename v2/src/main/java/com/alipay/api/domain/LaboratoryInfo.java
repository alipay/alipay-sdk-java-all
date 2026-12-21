package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 可传输实验室信息，由支付宝侧定义json格式
 *
 * @author auto create
 * @since 1.0, 2026-12-08 09:53:03
 */
public class LaboratoryInfo extends AlipayObject {

	private static final long serialVersionUID = 4532513446241187315L;

	/**
	 * 实验室地址
	 */
	@ApiField("address")
	private String address;

	/**
	 * 实验室图片
	 */
	@ApiField("image_url")
	private String imageUrl;

	/**
	 * 实验室纬度（如有；"骑手距实验室"距离计算用）单位度
	 */
	@ApiField("latitude")
	private String latitude;

	/**
	 * 实验室经度（京东同步实验室数据时推送，如有；"骑手距实验室"距离计算用）单位度
	 */
	@ApiField("longitude")
	private String longitude;

	/**
	 * 实验室名称
	 */
	@ApiField("name")
	private String name;

	public String getAddress() {
		return this.address;
	}
	public void setAddress(String address) {
		this.address = address;
	}

	public String getImageUrl() {
		return this.imageUrl;
	}
	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}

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

	public String getName() {
		return this.name;
	}
	public void setName(String name) {
		this.name = name;
	}

}
