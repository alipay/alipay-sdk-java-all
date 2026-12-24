package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.AcademicScheduleInfo;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.educate.academic.schedule.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-07 13:53:02
 */
public class AlipayCommerceEducateAcademicScheduleQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 2697538243116694285L;

	/** 
	 * null
	 */
	@ApiListField("schedule_list")
	@ApiField("academic_schedule_info")
	private List<AcademicScheduleInfo> scheduleList;

	/** 
	 * 总条数
	 */
	@ApiField("total")
	private String total;

	public void setScheduleList(List<AcademicScheduleInfo> scheduleList) {
		this.scheduleList = scheduleList;
	}
	public List<AcademicScheduleInfo> getScheduleList( ) {
		return this.scheduleList;
	}

	public void setTotal(String total) {
		this.total = total;
	}
	public String getTotal( ) {
		return this.total;
	}

}
