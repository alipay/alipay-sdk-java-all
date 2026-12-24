package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 周期排课分页查询
 *
 * @author auto create
 * @since 1.0, 2026-12-07 13:53:02
 */
public class AlipayCommerceEducateAcademicScheduleQueryModel extends AlipayObject {

	private static final long serialVersionUID = 4885749483621323873L;

	/**
	 * 班号
	 */
	@ApiField("class_no")
	private String classNo;

	/**
	 * 学校
	 */
	@ApiField("inst_id")
	private String instId;

	/**
	 * 页号
	 */
	@ApiField("page_no")
	private String pageNo;

	/**
	 * 页大小，一页多少条目
	 */
	@ApiField("page_size")
	private String pageSize;

	/**
	 * 老师工号
	 */
	@ApiField("teacher_employee_no")
	private String teacherEmployeeNo;

	public String getClassNo() {
		return this.classNo;
	}
	public void setClassNo(String classNo) {
		this.classNo = classNo;
	}

	public String getInstId() {
		return this.instId;
	}
	public void setInstId(String instId) {
		this.instId = instId;
	}

	public String getPageNo() {
		return this.pageNo;
	}
	public void setPageNo(String pageNo) {
		this.pageNo = pageNo;
	}

	public String getPageSize() {
		return this.pageSize;
	}
	public void setPageSize(String pageSize) {
		this.pageSize = pageSize;
	}

	public String getTeacherEmployeeNo() {
		return this.teacherEmployeeNo;
	}
	public void setTeacherEmployeeNo(String teacherEmployeeNo) {
		this.teacherEmployeeNo = teacherEmployeeNo;
	}

}
