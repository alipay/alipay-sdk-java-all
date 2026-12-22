package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 选课学生批量添加
 *
 * @author auto create
 * @since 1.0, 2026-12-07 13:03:03
 */
public class AlipayCommerceEducateAcademicEnrollmentBatchcreateModel extends AlipayObject {

	private static final long serialVersionUID = 5244767837393952233L;

	/**
	 * 班号
	 */
	@ApiField("class_no")
	private String classNo;

	/**
	 * 学校ID
	 */
	@ApiField("inst_id")
	private String instId;

	/**
	 * null
	 */
	@ApiListField("student_employee_nos")
	@ApiField("string")
	private List<String> studentEmployeeNos;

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

	public List<String> getStudentEmployeeNos() {
		return this.studentEmployeeNos;
	}
	public void setStudentEmployeeNos(List<String> studentEmployeeNos) {
		this.studentEmployeeNos = studentEmployeeNos;
	}

}
