package com.alipay.api.domain;

import java.util.Date;
import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-12-07 13:53:02
 */
public class AcademicScheduleInfo extends AlipayObject {

	private static final long serialVersionUID = 1291625585822293374L;

	/**
	 * 班号
	 */
	@ApiField("class_no")
	private String classNo;

	/**
	 * 常见时间
	 */
	@ApiField("created_at")
	private Date createdAt;

	/**
	 * null
	 */
	@ApiListField("day_of_week")
	@ApiField("number")
	private List<Long> dayOfWeek;

	/**
	 * null
	 */
	@ApiListField("period_list")
	@ApiField("number")
	private List<Long> periodList;

	/**
	 * 教室ID
	 */
	@ApiField("place_id")
	private String placeId;

	/**
	 * 排课ID
	 */
	@ApiField("schedule_id")
	private String scheduleId;

	/**
	 * 最近更新时间
	 */
	@ApiField("updated_at")
	private Date updatedAt;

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

	public Date getCreatedAt() {
		return this.createdAt;
	}
	public void setCreatedAt(Date createdAt) {
		this.createdAt = createdAt;
	}

	public List<Long> getDayOfWeek() {
		return this.dayOfWeek;
	}
	public void setDayOfWeek(List<Long> dayOfWeek) {
		this.dayOfWeek = dayOfWeek;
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

	public String getScheduleId() {
		return this.scheduleId;
	}
	public void setScheduleId(String scheduleId) {
		this.scheduleId = scheduleId;
	}

	public Date getUpdatedAt() {
		return this.updatedAt;
	}
	public void setUpdatedAt(Date updatedAt) {
		this.updatedAt = updatedAt;
	}

	public List<Long> getWeekList() {
		return this.weekList;
	}
	public void setWeekList(List<Long> weekList) {
		this.weekList = weekList;
	}

}
