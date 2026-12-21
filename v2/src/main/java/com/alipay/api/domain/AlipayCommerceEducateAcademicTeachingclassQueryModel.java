package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 教学班分页查询
 *
 * @author auto create
 * @since 1.0, 2026-12-04 18:23:00
 */
public class AlipayCommerceEducateAcademicTeachingclassQueryModel extends AlipayObject {

	private static final long serialVersionUID = 2471689497291242343L;

	/**
	 * 班号
	 */
	@ApiField("class_no")
	private String classNo;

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
	 * 是否有规则
	 */
	@ApiField("has_rule")
	private Boolean hasRule;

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
	 * 页大小，多少条数据
	 */
	@ApiField("page_size")
	private Long pageSize;

	/**
	 * 规则ID
	 */
	@ApiField("rule_id")
	private String ruleId;

	/**
	 * 学期ID
	 */
	@ApiField("semester_id")
	private String semesterId;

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

	public Boolean getHasRule() {
		return this.hasRule;
	}
	public void setHasRule(Boolean hasRule) {
		this.hasRule = hasRule;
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

	public String getRuleId() {
		return this.ruleId;
	}
	public void setRuleId(String ruleId) {
		this.ruleId = ruleId;
	}

	public String getSemesterId() {
		return this.semesterId;
	}
	public void setSemesterId(String semesterId) {
		this.semesterId = semesterId;
	}

	public String getTeacherEmployeeNo() {
		return this.teacherEmployeeNo;
	}
	public void setTeacherEmployeeNo(String teacherEmployeeNo) {
		this.teacherEmployeeNo = teacherEmployeeNo;
	}

}
