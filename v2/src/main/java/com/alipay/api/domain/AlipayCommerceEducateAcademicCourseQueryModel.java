package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 课程分页查询
 *
 * @author auto create
 * @since 1.0, 2026-12-07 13:53:03
 */
public class AlipayCommerceEducateAcademicCourseQueryModel extends AlipayObject {

	private static final long serialVersionUID = 2182291277454465348L;

	/**
	 * 课程编码
	 */
	@ApiField("course_code")
	private String courseCode;

	/**
	 * 课程名称
	 */
	@ApiField("course_name")
	private String courseName;

	/**
	 * 课程类型：REQUIRED必修，ELECTIVE选修
	 */
	@ApiField("course_type")
	private String courseType;

	/**
	 * 学校ID
	 */
	@ApiField("inst_id")
	private String instId;

	/**
	 * 页号
	 */
	@ApiField("page_no")
	private Long pageNo;

	/**
	 * 也大小
	 */
	@ApiField("page_size")
	private Long pageSize;

	public String getCourseCode() {
		return this.courseCode;
	}
	public void setCourseCode(String courseCode) {
		this.courseCode = courseCode;
	}

	public String getCourseName() {
		return this.courseName;
	}
	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}

	public String getCourseType() {
		return this.courseType;
	}
	public void setCourseType(String courseType) {
		this.courseType = courseType;
	}

	public String getInstId() {
		return this.instId;
	}
	public void setInstId(String instId) {
		this.instId = instId;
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
