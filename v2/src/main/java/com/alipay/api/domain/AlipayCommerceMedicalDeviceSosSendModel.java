package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 设备SOS求助服务
 *
 * @author auto create
 * @since 1.0, 2026-11-09 15:32:59
 */
public class AlipayCommerceMedicalDeviceSosSendModel extends AlipayObject {

	private static final long serialVersionUID = 8541771499681114575L;

	/**
	 * 本次求助的详细文字地址
	 */
	@ApiField("address")
	private String address;

	/**
	 * 当前厂商应用下的用户授权标识 aqOpenId；取消时传原求助用户
	 */
	@ApiField("aq_user_id")
	private String aqUserId;

	/**
	 * START 不传；CANCEL 使用原求助返回的援助单号
	 */
	@ApiField("assistance_id")
	private String assistanceId;

	/**
	 * 与设备绑定时使用的设备标识一致；CANCEL 可不传，传入时须与原援助设备一致
	 */
	@ApiField("device_id")
	private String deviceId;

	/**
	 * 十进制度数，取值范围为 -90～90
	 */
	@ApiField("latitude")
	private String latitude;

	/**
	 * 本次定位发生时间，采用带时区的 ISO 8601 格式
	 */
	@ApiField("location_at")
	private String locationAt;

	/**
	 * 01：WGS84；02：GCJ02；03：BD09
	 */
	@ApiField("location_type")
	private String locationType;

	/**
	 * 十进制度数，取值范围为 -180～180
	 */
	@ApiField("longitude")
	private String longitude;

	/**
	 * 带时区的 ISO 8601 时间
	 */
	@ApiField("occurred_at")
	private String occurredAt;

	/**
	 * START：发起求助；CANCEL：取消求助
	 */
	@ApiField("operation_type")
	private String operationType;

	public String getAddress() {
		return this.address;
	}
	public void setAddress(String address) {
		this.address = address;
	}

	public String getAqUserId() {
		return this.aqUserId;
	}
	public void setAqUserId(String aqUserId) {
		this.aqUserId = aqUserId;
	}

	public String getAssistanceId() {
		return this.assistanceId;
	}
	public void setAssistanceId(String assistanceId) {
		this.assistanceId = assistanceId;
	}

	public String getDeviceId() {
		return this.deviceId;
	}
	public void setDeviceId(String deviceId) {
		this.deviceId = deviceId;
	}

	public String getLatitude() {
		return this.latitude;
	}
	public void setLatitude(String latitude) {
		this.latitude = latitude;
	}

	public String getLocationAt() {
		return this.locationAt;
	}
	public void setLocationAt(String locationAt) {
		this.locationAt = locationAt;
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

	public String getOccurredAt() {
		return this.occurredAt;
	}
	public void setOccurredAt(String occurredAt) {
		this.occurredAt = occurredAt;
	}

	public String getOperationType() {
		return this.operationType;
	}
	public void setOperationType(String operationType) {
		this.operationType = operationType;
	}

}
