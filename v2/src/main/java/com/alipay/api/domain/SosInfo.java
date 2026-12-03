package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * SOS救援信息
 *
 * @author auto create
 * @since 1.0, 2026-11-06 10:20:04
 */
public class SosInfo extends AlipayObject {

	private static final long serialVersionUID = 6718399637144596964L;

	/**
	 * 报警文字地址
	 */
	@ApiField("alert_address_info")
	private String alertAddressInfo;

	/**
	 * 固定值 03：第三方系统用户id
	 */
	@ApiField("id_type")
	private String idType;

	/**
	 * 呼救设备IMEI
	 */
	@ApiField("imei")
	private String imei;

	/**
	 * 是否本人（0本人 1非本人，默认本人）
	 */
	@ApiField("is_self")
	private String isSelf;

	/**
	 * 维度
	 */
	@ApiField("latitude")
	private String latitude;

	/**
	 * 坐标类型：01:"wgs84"; 02:" gcj02"; 03: "bd09"
	 */
	@ApiField("location_type")
	private String locationType;

	/**
	 * 经度
	 */
	@ApiField("longitude")
	private String longitude;

	/**
	 * 用户填写地址
	 */
	@ApiField("user_address_info")
	private String userAddressInfo;

	public String getAlertAddressInfo() {
		return this.alertAddressInfo;
	}
	public void setAlertAddressInfo(String alertAddressInfo) {
		this.alertAddressInfo = alertAddressInfo;
	}

	public String getIdType() {
		return this.idType;
	}
	public void setIdType(String idType) {
		this.idType = idType;
	}

	public String getImei() {
		return this.imei;
	}
	public void setImei(String imei) {
		this.imei = imei;
	}

	public String getIsSelf() {
		return this.isSelf;
	}
	public void setIsSelf(String isSelf) {
		this.isSelf = isSelf;
	}

	public String getLatitude() {
		return this.latitude;
	}
	public void setLatitude(String latitude) {
		this.latitude = latitude;
	}

	public String getLocationType() {
		return this.locationType;
	}
	public void setLocationType(String locationType) {
		this.locationType = locationType;
	}

	public String getLongitude() {
		return this.longitude;
	}
	public void setLongitude(String longitude) {
		this.longitude = longitude;
	}

	public String getUserAddressInfo() {
		return this.userAddressInfo;
	}
	public void setUserAddressInfo(String userAddressInfo) {
		this.userAddressInfo = userAddressInfo;
	}

}
