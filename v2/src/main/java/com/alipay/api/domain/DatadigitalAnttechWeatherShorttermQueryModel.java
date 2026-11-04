package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 短临降水查询请求
 *
 * @author auto create
 * @since 1.0, 2026-10-31 20:17:58
 */
public class DatadigitalAnttechWeatherShorttermQueryModel extends AlipayObject {

	private static final long serialVersionUID = 4756946248732596646L;

	/**
	 * 蚂蚁数科气象服务产品码，找蚂蚁数科运营同学获取
	 */
	@ApiField("agreement_code")
	private String agreementCode;

	/**
	 * 查询地区的城市名称，支持全称或简称。
	 */
	@ApiField("city")
	private String city;

	/**
	 * 查询地区的区县名称，支持全称或简称。
	 */
	@ApiField("district")
	private String district;

	/**
	 * 纬度，表示地理位置的纬度坐标，单位为度
	 */
	@ApiField("latitude")
	private String latitude;

	/**
	 * 经度，表示地理位置的经度坐标，单位为度。
	 */
	@ApiField("longitude")
	private String longitude;

	/**
	 * 查询地区的省份名称，支持全称或简称。
	 */
	@ApiField("province")
	private String province;

	/**
	 * 请求 ID
	 */
	@ApiField("request_id")
	private String requestId;

	public String getAgreementCode() {
		return this.agreementCode;
	}
	public void setAgreementCode(String agreementCode) {
		this.agreementCode = agreementCode;
	}

	public String getCity() {
		return this.city;
	}
	public void setCity(String city) {
		this.city = city;
	}

	public String getDistrict() {
		return this.district;
	}
	public void setDistrict(String district) {
		this.district = district;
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

	public String getProvince() {
		return this.province;
	}
	public void setProvince(String province) {
		this.province = province;
	}

	public String getRequestId() {
		return this.requestId;
	}
	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}

}
