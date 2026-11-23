package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 生态厂商设备授权变更通知接口
 *
 * @author auto create
 * @since 1.0, 2026-11-09 15:37:59
 */
public class AlipayCommerceMedicalDeviceAuthorizationNotifyModel extends AlipayObject {

	private static final long serialVersionUID = 1815878267235763621L;

	/**
	 * 阿福 OAuth 授权换码获取的用户标识，用于识别设备所属用户。
	 */
	@ApiField("aq_user_id")
	private String aqUserId;

	/**
	 * 设备实际绑定或解绑时间，采用 ISO 8601 格式，必须携带时区。
	 */
	@ApiField("change_at")
	private String changeAt;

	/**
	 * 设备类别：SMART_WATCH 表示智能手表，SMART_BAND 表示手环。
	 */
	@ApiField("device_category")
	private String deviceCategory;

	/**
	 * 厂商侧设备唯一标识，授权、取消授权及指标数据上报时保持一致。
	 */
	@ApiField("device_id")
	private String deviceId;

	/**
	 * 厂商定义的设备产品型号。
	 */
	@ApiField("device_model")
	private String deviceModel;

	/**
	 * 设备的名称，用于设备信息展示。
	 */
	@ApiField("device_name")
	private String deviceName;

	/**
	 * 设备的蜂窝通信识别码，通常为15位数字，不支持蜂窝通信的设备可不传。
	 */
	@ApiField("imei")
	private String imei;

	/**
	 * 设备授权操作类型：AUTHORIZE 表示授权，CANCEL 表示取消授权。
	 */
	@ApiField("operation_type")
	private String operationType;

	public String getAqUserId() {
		return this.aqUserId;
	}
	public void setAqUserId(String aqUserId) {
		this.aqUserId = aqUserId;
	}

	public String getChangeAt() {
		return this.changeAt;
	}
	public void setChangeAt(String changeAt) {
		this.changeAt = changeAt;
	}

	public String getDeviceCategory() {
		return this.deviceCategory;
	}
	public void setDeviceCategory(String deviceCategory) {
		this.deviceCategory = deviceCategory;
	}

	public String getDeviceId() {
		return this.deviceId;
	}
	public void setDeviceId(String deviceId) {
		this.deviceId = deviceId;
	}

	public String getDeviceModel() {
		return this.deviceModel;
	}
	public void setDeviceModel(String deviceModel) {
		this.deviceModel = deviceModel;
	}

	public String getDeviceName() {
		return this.deviceName;
	}
	public void setDeviceName(String deviceName) {
		this.deviceName = deviceName;
	}

	public String getImei() {
		return this.imei;
	}
	public void setImei(String imei) {
		this.imei = imei;
	}

	public String getOperationType() {
		return this.operationType;
	}
	public void setOperationType(String operationType) {
		this.operationType = operationType;
	}

}
