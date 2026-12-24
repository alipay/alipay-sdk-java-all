package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 课程修改
 *
 * @author auto create
 * @since 1.0, 2026-12-07 12:53:03
 */
public class AlipayCommerceEducateAcademicCourseModifyModel extends AlipayObject {

	private static final long serialVersionUID = 1673124164759327995L;

	/**
	 * null
	 */
	@ApiListField("courses")
	@ApiField("academic_course")
	private List<AcademicCourse> courses;

	/**
	 * 学校id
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
