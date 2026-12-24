package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 课程创建
 *
 * @author auto create
 * @since 1.0, 2026-12-07 13:58:04
 */
public class AlipayCommerceEducateAcademicCourseCreateModel extends AlipayObject {

	private static final long serialVersionUID = 5257225259475397476L;

	/**
	 * null
	 */
	@ApiListField("courses")
	@ApiField("academic_course")
	private List<AcademicCourse> courses;

	/**
	 * 学校ID
	 */
	@ApiField("inst_id")
	private String instId;

	public List<AcademicCourse> getCourses() {
		return this.courses;
	}
	public void setCourses(List<AcademicCourse> courses) {
		this.courses = courses;
	}

	public String getInstId() {
		return this.instId;
	}
	public void setInstId(String instId) {
		this.instId = instId;
	}

}
