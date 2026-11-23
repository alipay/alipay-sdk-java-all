package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 操作记录详情列表
 *
 * @author auto create
 * @since 1.0, 2026-11-03 09:58:01
 */
public class OperateLogDetailResponse extends AlipayObject {

	private static final long serialVersionUID = 2325154527419277558L;

	/**
	 * 操作时间，格式 yyyy-MM-dd HH:mm:ss
	 */
	@ApiField("date")
	private String date;

	/**
	 * 操作记录ID
	 */
	@ApiField("id")
	private String id;

	/**
	 * null
	 */
	@ApiListField("operate_details")
	@ApiField("string")
	private List<String> operateDetails;

	/**
	 * 操作IP，已脱敏，可能为空
	 */
	@ApiField("operate_ip")
	private String operateIp;

	/**
	 * 操作来源枚举名，如 PORTAL、MAPI
	 */
	@ApiField("operate_source")
	private String operateSource;

	/**
	 * 操作来源中文描述
	 */
	@ApiField("operate_source_zh")
	private String operateSourceZh;

	/**
	 * 操作人信息，已脱敏
	 */
	@ApiField("operation_staff_name")
	private String operationStaffName;

	/**
	 * 操作角色枚举名，如 MASTER等
	 */
	@ApiField("operation_staff_type")
	private String operationStaffType;

	/**
	 * 操作角色中文描述
	 */
	@ApiField("operation_staff_type_zh")
	private String operationStaffTypeZh;

	/**
	 * 操作目标维度枚举名，如 PLAN、CREATIVE
	 */
	@ApiField("operation_target")
	private String operationTarget;

	/**
	 * 操作目标维度中文名称
	 */
	@ApiField("operation_target_zh")
	private String operationTargetZh;

	/**
	 * 操作动作枚举名，如 NEW、MODIFY、DELETE
	 */
	@ApiField("operation_type")
	private String operationType;

	/**
	 * 操作动作中文描述
	 */
	@ApiField("operation_type_zh")
	private String operationTypeZh;

	/**
	 * 操作对象ID，可能为空字符串
	 */
	@ApiField("target_id")
	private String targetId;

	/**
	 * 操作对象名称，可能为空
	 */
	@ApiField("target_name")
	private String targetName;

	public String getDate() {
		return this.date;
	}
	public void setDate(String date) {
		this.date = date;
	}

	public String getId() {
		return this.id;
	}
	public void setId(String id) {
		this.id = id;
	}

	public List<String> getOperateDetails() {
		return this.operateDetails;
	}
	public void setOperateDetails(List<String> operateDetails) {
		this.operateDetails = operateDetails;
	}

	public String getOperateIp() {
		return this.operateIp;
	}
	public void setOperateIp(String operateIp) {
		this.operateIp = operateIp;
	}

	public String getOperateSource() {
		return this.operateSource;
	}
	public void setOperateSource(String operateSource) {
		this.operateSource = operateSource;
	}

	public String getOperateSourceZh() {
		return this.operateSourceZh;
	}
	public void setOperateSourceZh(String operateSourceZh) {
		this.operateSourceZh = operateSourceZh;
	}

	public String getOperationStaffName() {
		return this.operationStaffName;
	}
	public void setOperationStaffName(String operationStaffName) {
		this.operationStaffName = operationStaffName;
	}

	public String getOperationStaffType() {
		return this.operationStaffType;
	}
	public void setOperationStaffType(String operationStaffType) {
		this.operationStaffType = operationStaffType;
	}

	public String getOperationStaffTypeZh() {
		return this.operationStaffTypeZh;
	}
	public void setOperationStaffTypeZh(String operationStaffTypeZh) {
		this.operationStaffTypeZh = operationStaffTypeZh;
	}

	public String getOperationTarget() {
		return this.operationTarget;
	}
	public void setOperationTarget(String operationTarget) {
		this.operationTarget = operationTarget;
	}

	public String getOperationTargetZh() {
		return this.operationTargetZh;
	}
	public void setOperationTargetZh(String operationTargetZh) {
		this.operationTargetZh = operationTargetZh;
	}

	public String getOperationType() {
		return this.operationType;
	}
	public void setOperationType(String operationType) {
		this.operationType = operationType;
	}

	public String getOperationTypeZh() {
		return this.operationTypeZh;
	}
	public void setOperationTypeZh(String operationTypeZh) {
		this.operationTypeZh = operationTypeZh;
	}

	public String getTargetId() {
		return this.targetId;
	}
	public void setTargetId(String targetId) {
		this.targetId = targetId;
	}

	public String getTargetName() {
		return this.targetName;
	}
	public void setTargetName(String targetName) {
		this.targetName = targetName;
	}

}
