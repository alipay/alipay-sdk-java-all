package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 教学班修改
 *
 * @author auto create
 * @since 1.0, 2026-12-07 13:53:02
 */
public class AlipayCommerceEducateAcademicTeachingclassModifyModel extends AlipayObject {

	private static final long serialVersionUID = 4775232875646775696L;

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
	@ApiListField("node_ids")
	@ApiField("string")
	private List<String> nodeIds;

	/**
	 * 签到规则ID
	 */
	@ApiField("rule_id")
	private String ruleId;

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

	public List<String> getTeacherEmployeeNos() {
		return this.teacherEmployeeNos;
	}
	public void setTeacherEmployeeNos(List<String> teacherEmployeeNos) {
		this.teacherEmployeeNos = teacherEmployeeNos;
	}

}
