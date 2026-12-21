package com.alipay.api.domain;

import java.util.Date;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 品牌活动报名信息查询
 *
 * @author auto create
 * @since 1.0, 2026-12-10 14:33:04
 */
public class AlipayCommerceCareerOpenbaseBrandrecruitmentQueryModel extends AlipayObject {

	private static final long serialVersionUID = 8464563397969522454L;

	/**
	 * 报名唯一标识，可选；传入时只查询该报名，并与其他筛选条件同时生效。
	 */
	@ApiField("apply_id")
	private String applyId;

	/**
	 * 报名时间筛选终点，不包含该时刻；北京时间 yyyy-MM-dd HH:mm:ss。起止同时传入时结束时间须晚于开始时间。
	 */
	@ApiField("apply_time_end")
	private Date applyTimeEnd;

	/**
	 * 报名时间筛选起点，包含该时刻；北京时间 yyyy-MM-dd HH:mm:ss。
	 */
	@ApiField("apply_time_start")
	private Date applyTimeStart;

	/**
	 * 品牌活动需求单业务号，必填；仅能查询绑定给当前调用APPID的活动报名信息。
	 */
	@ApiField("biz_no")
	private String bizNo;

	/**
	 * 页码从1开始，默认1。
	 */
	@ApiField("page_no")
	private Long pageNo;

	/**
	 * 每页条数，默认20，最大100。
	 */
	@ApiField("page_size")
	private Long pageSize;

	public String getApplyId() {
		return this.applyId;
	}
	public void setApplyId(String applyId) {
		this.applyId = applyId;
	}

	public Date getApplyTimeEnd() {
		return this.applyTimeEnd;
	}
	public void setApplyTimeEnd(Date applyTimeEnd) {
		this.applyTimeEnd = applyTimeEnd;
	}

	public Date getApplyTimeStart() {
		return this.applyTimeStart;
	}
	public void setApplyTimeStart(Date applyTimeStart) {
		this.applyTimeStart = applyTimeStart;
	}

	public String getBizNo() {
		return this.bizNo;
	}
	public void setBizNo(String bizNo) {
		this.bizNo = bizNo;
	}

	public Long getPageNo() {
		return this.pageNo;
	}
	public void setPageNo(Long pageNo) {
		this.pageNo = pageNo;
	}

	public Long getPageSize() {
		return this.pageSize;
	}
	public void setPageSize(Long pageSize) {
		this.pageSize = pageSize;
	}

}
