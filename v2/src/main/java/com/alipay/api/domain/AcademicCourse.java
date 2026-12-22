package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-12-07 13:58:04
 */
public class AcademicCourse extends AlipayObject {

	private static final long serialVersionUID = 3817649539658977135L;

	/**
	 * 课程编码，学校内唯一
	 */
	@ApiField("course_code")
	private String courseCode;

	/**
	 * 课程名称
	 */
	@ApiField("course_name")
	private String courseName;

	/**
	 * 选修课/必修课
	 */
	@ApiField("course_type")
	private String courseType;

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

}
