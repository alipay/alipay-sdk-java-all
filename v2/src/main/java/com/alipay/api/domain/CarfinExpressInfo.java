package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 快递信息
 *
 * @author auto create
 * @since 1.0, 2026-11-25 10:55:57
 */
public class CarfinExpressInfo extends AlipayObject {

	private static final long serialVersionUID = 1524574594589317113L;

	/**
	 * 预约上门时间 yyyy-MM-dd hh:mm:ss
	 */
	@ApiField("appointment_time")
	private String appointmentTime;

	/**
	 * 快递员姓名
	 */
	@ApiField("courier_name")
	private String courierName;

	/**
	 * 快递员手机号
	 */
	@ApiField("courier_phone")
	private String courierPhone;

	/**
	 * 快递公司
	 */
	@ApiField("express_org_name")
	private String expressOrgName;

	/**
	 * 寄件人信息
	 */
	@ApiField("sender_info")
	private XhExpressPostInfo senderInfo;

	/**
	 * 运单号
	 */
	@ApiField("tracking_no")
	private String trackingNo;

	public String getAppointmentTime() {
		return this.appointmentTime;
	}
	public void setAppointmentTime(String appointmentTime) {
		this.appointmentTime = appointmentTime;
	}

	public String getCourierName() {
		return this.courierName;
	}
	public void setCourierName(String courierName) {
		this.courierName = courierName;
	}

	public String getCourierPhone() {
		return this.courierPhone;
	}
	public void setCourierPhone(String courierPhone) {
		this.courierPhone = courierPhone;
	}

	public String getExpressOrgName() {
		return this.expressOrgName;
	}
	public void setExpressOrgName(String expressOrgName) {
		this.expressOrgName = expressOrgName;
	}

	public XhExpressPostInfo getSenderInfo() {
		return this.senderInfo;
	}
	public void setSenderInfo(XhExpressPostInfo senderInfo) {
		this.senderInfo = senderInfo;
	}

	public String getTrackingNo() {
		return this.trackingNo;
	}
	public void setTrackingNo(String trackingNo) {
		this.trackingNo = trackingNo;
	}

}
