package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.educate.academic.schedule.create response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-07 12:58:02
 */
public class AlipayCommerceEducateAcademicScheduleCreateResponse extends AlipayResponse {

	private static final long serialVersionUID = 8873796627488441145L;

	/** 
	 * 排课ID
	 */
	@ApiField("schedule_id")
	private String scheduleId;

	public void setScheduleId(String scheduleId) {
		this.scheduleId = scheduleId;
	}
	public String getScheduleId( ) {
		return this.scheduleId;
	}

}
