package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-12-04 18:23:00
 */
public class AcademicTeachingClassInfo extends AlipayObject {

	private static final long serialVersionUID = 5457221937188795697L;

	/**
	 * 学校内唯一教学班编号
	 */
	@ApiField("class_no")
	private String classNo;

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

	/**
	 * null
	 */
	@ApiListField("department_list")
	@ApiField("academic_teaching_class_node_info")
	private List<AcademicTeachingClassNodeInfo> departmentList;

	/**
	 * 教学班直接绑定优先，否则继承课程规则；无关联时为空
	 */
	@ApiField("rule_id")
	private String ruleId;

	/**
	 * 教学班所属学期ID
	 */
	@ApiField("semester_id")
	private String semesterId;

	/**
	 * 教学班所属学期名称
	 */
	@ApiField("semester_name")
	private String semesterName;

	/**
	 * null
	 */
	@ApiListField("teachers")
	@ApiField("academic_roster_info")
	private List<AcademicRosterInfo> teachers;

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

	public String getCourseType() {
		return this.courseType;
	}
	public void setCourseType(String courseType) {
		this.courseType = courseType;
	}

	public List<AcademicTeachingClassNodeInfo> getDepartmentList() {
		return this.departmentList;
	}
	public void setDepartmentList(List<AcademicTeachingClassNodeInfo> departmentList) {
		this.departmentList = departmentList;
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

	public String getSemesterName() {
		return this.semesterName;
	}
	public void setSemesterName(String semesterName) {
		this.semesterName = semesterName;
	}

	public List<AcademicRosterInfo> getTeachers() {
		return this.teachers;
	}
	public void setTeachers(List<AcademicRosterInfo> teachers) {
		this.teachers = teachers;
	}

}
