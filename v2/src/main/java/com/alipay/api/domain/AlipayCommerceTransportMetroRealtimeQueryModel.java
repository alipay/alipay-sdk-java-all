package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 城市地铁站点实时信息查询
 *
 * @author auto create
 * @since 1.0, 2026-11-12 11:28:03
 */
public class AlipayCommerceTransportMetroRealtimeQueryModel extends AlipayObject {

	private static final long serialVersionUID = 7484912466968439137L;

	/**
	 * 北京市城市代码
	 */
	@ApiField("city_code")
	private String cityCode;

	/**
	 * 苹果设备标识符
	 */
	@ApiField("idfa")
	private String idfa;

	/**
	 * 线路code
	 */
	@ApiField("line_code")
	private String lineCode;

	/**
	 * 安卓设备标识符
	 */
	@ApiField("oaid")
	private String oaid;

	/**
	 * 地铁站名称
	 */
	@ApiField("station_name")
	private String stationName;

	public String getCityCode() {
		return this.cityCode;
	}
	public void setCityCode(String cityCode) {
		this.cityCode = cityCode;
	}

	public String getIdfa() {
		return this.idfa;
	}
	public void setIdfa(String idfa) {
		this.idfa = idfa;
	}

	public String getLineCode() {
		return this.lineCode;
	}
	public void setLineCode(String lineCode) {
		this.lineCode = lineCode;
	}

	public String getOaid() {
		return this.oaid;
	}
	public void setOaid(String oaid) {
		this.oaid = oaid;
	}

	public String getStationName() {
		return this.stationName;
	}
	public void setStationName(String stationName) {
		this.stationName = stationName;
	}

}
