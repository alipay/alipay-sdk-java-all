package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 通过工号查询职能人员入参
 *
 * @author auto create
 * @since 1.0, 2026-12-08 16:36:11
 */
public class WorkNoOrgRoleQuery extends AlipayObject {

	private static final long serialVersionUID = 2411598383457816198L;

	/**
	 * 查询的节点类型
	 */
	@ApiField("node_type")
	private String nodeType;

	/**
	 * 员工的兼职账号，默认是主账号0，不同兼职账号部门不同，蚁符会根据工号+兼职账号查询归属部门，再根据角色和部门查询人员配置
	 */
	@ApiField("order_num")
	private Long orderNum;

	/**
	 * 查询蚁符传入的角色code
	 */
	@ApiField("role")
	private String role;

	/**
	 * 主站的租户id：ALIPW3CN，其他站点待定
	 */
	@ApiField("tnt_inst_id")
	private String tntInstId;

	/**
	 * 查询的人员工号，蚁符会跟这个工号查找员工归属部门，从而获取角色在这个部门的人员配置
	 */
	@ApiField("work_no")
	private String workNo;

	public String getNodeType() {
		return this.nodeType;
	}
	public void setNodeType(String nodeType) {
		this.nodeType = nodeType;
	}

	public Long getOrderNum() {
		return this.orderNum;
	}
	public void setOrderNum(Long orderNum) {
		this.orderNum = orderNum;
	}

	public String getRole() {
		return this.role;
	}
	public void setRole(String role) {
		this.role = role;
	}

	public String getTntInstId() {
		return this.tntInstId;
	}
	public void setTntInstId(String tntInstId) {
		this.tntInstId = tntInstId;
	}

	public String getWorkNo() {
		return this.workNo;
	}
	public void setWorkNo(String workNo) {
		this.workNo = workNo;
	}

}
