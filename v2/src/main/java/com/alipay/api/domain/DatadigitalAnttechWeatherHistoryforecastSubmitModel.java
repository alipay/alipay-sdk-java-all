package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 提交天气历史预测数据查询
 *
 * @author auto create
 * @since 1.0, 2026-10-28 20:17:55
 */
public class DatadigitalAnttechWeatherHistoryforecastSubmitModel extends AlipayObject {

	private static final long serialVersionUID = 5756974462279533983L;

	/**
	 * 已签约天气产品的合约编码，须与当前调用应用匹配。
	 */
	@ApiField("agreement_code")
	private String agreementCode;

	/**
	 * 地区方式的城市名称，可与province和district组合。存在同名城市时补充省份；使用行政区中心点查询，并受合约站点授权限制。
	 */
	@ApiField("city")
	private String city;

	/**
	 * 严格yyyy-MM-dd，包含当天；date_start≤date_end≤当前日期。
	 */
	@ApiField("date_end")
	private String dateEnd;

	/**
	 * 严格yyyy-MM-dd，包含当天；不得早于当前日期减三年，且不得晚于date_end。
	 */
	@ApiField("date_start")
	private String dateStart;

	/**
	 * 地区方式的区县名称。同名区县请补充省市以消除歧义；地区方式不可同时传longitude和latitude。
	 */
	@ApiField("district")
	private String district;

	/**
	 * 与经度成对传入，多个纬度用英文逗号分隔，数量和顺序必须与longitude对应，最多100组，范围[-90,90]。传经纬度时不可同时传省市区。
	 */
	@ApiField("latitude")
	private String latitude;

	/**
	 * 与纬度成对传入，多个经度用英文逗号分隔，和latitude按位置一一对应，最多100组，范围[-180,180]。经纬度与省市区输入二选一，解析后还需满足合约站点授权。
	 */
	@ApiField("longitude")
	private String longitude;

	/**
	 * 地区方式与经纬度方式二选一。地区方式至少填写一个省市区字段，并应唯一匹配行政区；可使用全称或简称，同名地区请补充上级地区，不支持逗号批量地区。
	 */
	@ApiField("province")
	private String province;

	/**
	 * 客户生成的唯一请求ID，最长128字符。同合约、同ID和相同规范化条件重复提交返回原受理结果，不创建新任务；同ID条件不同报冲突，重新导出请使用新ID。
	 */
	@ApiField("request_id")
	private String requestId;

	/**
	 * null
	 */
	@ApiListField("weather_variables")
	@ApiField("string")
	private List<String> weatherVariables;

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

	public String getDateEnd() {
		return this.dateEnd;
	}
	public void setDateEnd(String dateEnd) {
		this.dateEnd = dateEnd;
	}

	public String getDateStart() {
		return this.dateStart;
	}
	public void setDateStart(String dateStart) {
		this.dateStart = dateStart;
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

	public List<String> getWeatherVariables() {
		return this.weatherVariables;
	}
	public void setWeatherVariables(List<String> weatherVariables) {
		this.weatherVariables = weatherVariables;
	}

}
