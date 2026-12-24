package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 周期排课修改
 *
 * @author auto create
 * @since 1.0, 2026-12-07 12:58:02
 */
public class AlipayCommerceEducateAcademicScheduleModifyModel extends AlipayObject {

	private static final long serialVersionUID = 8581494411154813161L;

	/**
	 * 班号
	 */
	@ApiField("class_no")
	private String classNo;

	/**
	 * null
	 */
	@ApiListField("day_of_week")
	@ApiField("number")
	private List<Long> dayOfWeek;

	/**
	 * 学校ID
	 */
	@ApiField("inst_id")
	private String instId;

	/**
	 * null
	 */
	@ApiListField("period_list")
	@ApiField("number")
	private List<Long> periodList;

	/**
	 * 地点zid
	 */
	@ApiField("place_id")
	private String placeId;

	/**
	 * 幂等ID
	 */
	@ApiField("request_id")
	private String requestId;

	/**
	 * 排课ID
	 */
	@ApiField("schedule_id")
	private String scheduleId;

	/**
	 * null
	 */
	@ApiListField("week_list")
	@ApiField("number")
	private List<Long> weekList;

	public String getClassNo() {
		return this.classNo;
	}
	public void setClassNo(String classNo) {
		this.classNo = classNo;
	}

	public List<Long> getDayOfWeek() {
		return this.dayOfWeek;
	}
	public void setDayOfWeek(List<Long> dayOfWeek) {
		this.dayOfWeek = dayOfWeek;
	}

	public String getInstId() {
		return this.instId;
	}
	public void setInstId(String instId) {
		this.instId = instId;
	}

	public List<Long> getPeriodList() {
		return this.periodList;
	}
	public void setPeriodList(List<Long> periodList) {
		this.periodList = periodList;
	}

	public String getPlaceId() {
		return this.placeId;
	}
	public void setPlaceId(String placeId) {
		this.placeId = placeId;
	}

	public String getRequestId() {
		return this.requestId;
	}
	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}

	public String getScheduleId() {
		return this.scheduleId;
	}
	public void setScheduleId(String scheduleId) {
		this.scheduleId = scheduleId;
	}

	public List<Long> getWeekList() {
		return this.weekList;
	}
	public void setWeekList(List<Long> weekList) {
		this.weekList = weekList;
	}

}
