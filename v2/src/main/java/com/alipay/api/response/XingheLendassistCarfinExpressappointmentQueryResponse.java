package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: xinghe.lendassist.carfin.expressappointment.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-25 11:23:01
 */
public class XingheLendassistCarfinExpressappointmentQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 5414656329975616927L;

	/** 
	 * 预约时间列表
	 */
	@ApiField("appointment_list")
	private String appointmentList;

	public void setAppointmentList(String appointmentList) {
		this.appointmentList = appointmentList;
	}
	public String getAppointmentList( ) {
		return this.appointmentList;
	}

}
