package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 眼镜租赁订单同步接口
 *
 * @author auto create
 * @since 1.0, 2026-10-29 14:47:57
 */
public class AlipayCommerceRentGlassesLeaseSyncModel extends AlipayObject {

	private static final long serialVersionUID = 6556861145725834466L;

	/**
	 * 设备名称
	 */
	@ApiField("device_name")
	private String deviceName;

	/**
	 * 设备SN，眼镜厂商唯一设备号
	 */
	@ApiField("device_sn")
	private String deviceSn;

	/**
	 * 设备类型
	 */
	@ApiField("device_type")
	private String deviceType;

	/**
	 * 归还时间，yyyy-MM-dd HH:mm:ss 格式（北京时间）；lease_status=RETURNED 时必填
	 */
	@ApiField("end_time")
	private String endTime;

	/**
	 * 租赁状态 LEASED 或 RETURNED
	 */
	@ApiField("lease_status")
	private String leaseStatus;

	/**
	 * 用户支付宝openid
	 */
	@ApiField("open_id")
	private String openId;

	/**
	 * 外部租赁订单ID
	 */
	@ApiField("order_id")
	private String orderId;

	/**
	 * 用户手机号
	 */
	@ApiField("phone_no")
	private String phoneNo;

	/**
	 * 景区编码
	 */
	@ApiField("scenic_area_code")
	private String scenicAreaCode;

	/**
	 * 租赁开始时间，yyyy-MM-dd HH:mm:ss 格式（北京时间，如 2026-10-16 09:00:00）
	 */
	@ApiField("start_time")
	private String startTime;

	/**
	 * 用户支付宝uid
	 */
	@ApiField("user_id")
	private String userId;

	public String getDeviceName() {
		return this.deviceName;
	}
	public void setDeviceName(String deviceName) {
		this.deviceName = deviceName;
	}

	public String getDeviceSn() {
		return this.deviceSn;
	}
	public void setDeviceSn(String deviceSn) {
		this.deviceSn = deviceSn;
	}

	public String getDeviceType() {
		return this.deviceType;
	}
	public void setDeviceType(String deviceType) {
		this.deviceType = deviceType;
	}

	public String getEndTime() {
		return this.endTime;
	}
	public void setEndTime(String endTime) {
		this.endTime = endTime;
	}

	public String getLeaseStatus() {
		return this.leaseStatus;
	}
	public void setLeaseStatus(String leaseStatus) {
		this.leaseStatus = leaseStatus;
	}

	public String getOpenId() {
		return this.openId;
	}
	public void setOpenId(String openId) {
		this.openId = openId;
	}

	public String getOrderId() {
		return this.orderId;
	}
	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public String getPhoneNo() {
		return this.phoneNo;
	}
	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}

	public String getScenicAreaCode() {
		return this.scenicAreaCode;
	}
	public void setScenicAreaCode(String scenicAreaCode) {
		this.scenicAreaCode = scenicAreaCode;
	}

	public String getStartTime() {
		return this.startTime;
	}
	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}

	public String getUserId() {
		return this.userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}

}
