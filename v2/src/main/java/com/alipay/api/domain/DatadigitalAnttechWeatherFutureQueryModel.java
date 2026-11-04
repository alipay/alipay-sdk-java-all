package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 历史气象查询服务
 *
 * @author auto create
 * @since 1.0, 2026-10-31 20:16:41
 */
public class DatadigitalAnttechWeatherFutureQueryModel extends AlipayObject {

	private static final long serialVersionUID = 7257961956186288527L;

	/**
	 * 蚂蚁数科气象服务产品码，找蚂蚁数科运营同学获取
	 */
	@ApiField("agreement_code")
	private String agreementCode;

	/**
	 * 查询地区的城市名称，支持全称或简称。地区与经纬度二选一，同名地区请补充上级信息。
	 */
	@ApiField("city")
	private String city;

	/**
	 * 查询地区的区县名称，支持全称或简称。地区与经纬度二选一，同名地区请补充上级信息。
	 */
	@ApiField("district")
	private String district;

	/**
	 * 以今天为起点的需要预测天数,范围为 1 到 16 之间的整数，输入1则表示仅查询今天预测数据
	 */
	@ApiField("forecast_days")
	private Long forecastDays;

	/**
	 * 纬度，单位°
	 */
	@ApiField("latitude")
	private String latitude;

	/**
	 * 经度，单位 °
	 */
	@ApiField("longitude")
	private String longitude;

	/**
	 * 此前预测的天数, 为 1 到 5 之间的整数，此前几天的预测结果
	 */
	@ApiField("past_days")
	private Long pastDays;

	/**
	 * 查询地区的省份名称，支持全称或简称。地区与经纬度二选一，同名地区请补充上级信息。
	 */
	@ApiField("province")
	private String province;

	/**
	 * 请求ID
	 */
	@ApiField("request_id")
	private String requestId;

	/**
	 * 8 - Asia/Shanghai （北京时间，UTC+8）
	 */
	@ApiField("timezone")
	private String timezone;

	/**
	 * 气象变量查询标记
	 */
	@ApiField("weather_variables_mark")
	private WeatherVariablesMark weatherVariablesMark;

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

	public Long getForecastDays() {
		return this.forecastDays;
	}
	public void setForecastDays(Long forecastDays) {
		this.forecastDays = forecastDays;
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

	public Long getPastDays() {
		return this.pastDays;
	}
	public void setPastDays(Long pastDays) {
		this.pastDays = pastDays;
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

	public String getTimezone() {
		return this.timezone;
	}
	public void setTimezone(String timezone) {
		this.timezone = timezone;
	}

	public WeatherVariablesMark getWeatherVariablesMark() {
		return this.weatherVariablesMark;
	}
	public void setWeatherVariablesMark(WeatherVariablesMark weatherVariablesMark) {
		this.weatherVariablesMark = weatherVariablesMark;
	}

}
