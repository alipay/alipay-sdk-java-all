package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-12-07 11:28:01
 */
public class AcademicEnrollmentStudentInfo extends AlipayObject {

	private static final long serialVersionUID = 5643358583422441677L;

	/**
	 * 教学班班号
	 */
	@ApiField("class_no")
	private String classNo;

	/**
	 * 课程编号
	 */
	@ApiField("course_code")
	private String courseCode;

	/**
	 * 课程名称
	 */
	@ApiField("course_name")
	private String courseName;

	/**
	 * 学号
	 */
	@ApiField("employee_no")
	private String employeeNo;

	/**
	 * 学期ID
	 */
	@ApiField("semester_id")
	private String semesterId;

	/**
	 * 学期姓名
	 */
	@ApiField("semester_name")
	private String semesterName;

	/**
	 * 学生姓名
	 */
	@ApiField("student_name")
	private String studentName;

	/**
	 * null
	 */
	@ApiListField("teacher_name_list")
	@ApiField("string")
	private List<String> teacherNameList;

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

	public String getEmployeeNo() {
		return this.employeeNo;
	}
	public void setEmployeeNo(String employeeNo) {
		this.employeeNo = employeeNo;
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

	public String getStudentName() {
		return this.studentName;
	}
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	public List<String> getTeacherNameList() {
		return this.teacherNameList;
	}
	public void setTeacherNameList(List<String> teacherNameList) {
		this.teacherNameList = teacherNameList;
	}

}
