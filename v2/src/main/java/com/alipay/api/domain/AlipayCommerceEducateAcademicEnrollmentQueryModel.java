package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 选修课学生分页查询
 *
 * @author auto create
 * @since 1.0, 2026-12-07 11:28:01
 */
public class AlipayCommerceEducateAcademicEnrollmentQueryModel extends AlipayObject {

	private static final long serialVersionUID = 7535444639831225879L;

	/**
	 * 班号
	 */
	@ApiField("class_no")
	private String classNo;

	/**
	 * 学校内唯一课程编码，按编码精确筛选选课学生
	 */
	@ApiField("course_code")
	private String courseCode;

	/**
	 * 学校ID
	 */
	@ApiField("inst_id")
	private String instId;

	/**
	 * 页号
	 */
	@ApiField("page_no")
	private String pageNo;

	/**
	 * 页大小，有多少个学生
	 */
	@ApiField("page_size")
	private String pageSize;

	/**
	 * 学号
	 */
	@ApiField("student_employee_no")
	private String studentEmployeeNo;

	/**
	 * 学生姓名
	 */
	@ApiField("student_name")
	private String studentName;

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

	public String getStudentEmployeeNo() {
		return this.studentEmployeeNo;
	}
	public void setStudentEmployeeNo(String studentEmployeeNo) {
		this.studentEmployeeNo = studentEmployeeNo;
	}

	public String getStudentName() {
		return this.studentName;
	}
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

}
