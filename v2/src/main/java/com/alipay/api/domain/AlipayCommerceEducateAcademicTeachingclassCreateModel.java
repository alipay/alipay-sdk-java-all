package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 教学班创建
 *
 * @author auto create
 * @since 1.0, 2026-12-04 18:18:05
 */
public class AlipayCommerceEducateAcademicTeachingclassCreateModel extends AlipayObject {

	private static final long serialVersionUID = 2553444492354523184L;

	/**
	 * 课程编号
	 */
	@ApiField("class_no")
	private String classNo;

	/**
	 * 课程编码
	 */
	@ApiField("course_no")
	private String courseNo;

	/**
	 * 学校id
	 */
	@ApiField("inst_id")
	private String instId;

	/**
	 * null
	 */
	@ApiListField("node_ids")
	@ApiField("string")
	private List<String> nodeIds;

	/**
	 * 签到规则ID
	 */
	@ApiField("rule_id")
	private String ruleId;

	/**
	 * 学期id
	 */
	@ApiField("semester_id")
	private String semesterId;

	/**
	 * null
	 */
	@ApiListField("teacher_employee_nos")
	@ApiField("string")
	private List<String> teacherEmployeeNos;

	public String getClassNo() {
		return this.classNo;
	}
	public void setClassNo(String classNo) {
		this.classNo = classNo;
	}

	public String getCourseNo() {
		return this.courseNo;
	}
	public void setCourseNo(String courseNo) {
		this.courseNo = courseNo;
	}

	public String getInstId() {
		return this.instId;
	}
	public void setInstId(String instId) {
		this.instId = instId;
	}

	public List<String> getNodeIds() {
		return this.nodeIds;
	}
	public void setNodeIds(List<String> nodeIds) {
		this.nodeIds = nodeIds;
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

	public List<String> getTeacherEmployeeNos() {
		return this.teacherEmployeeNos;
	}
	public void setTeacherEmployeeNos(List<String> teacherEmployeeNos) {
		this.teacherEmployeeNos = teacherEmployeeNos;
	}

}
