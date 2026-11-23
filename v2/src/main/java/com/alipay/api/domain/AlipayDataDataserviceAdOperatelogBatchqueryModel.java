package com.alipay.api.domain;

import java.util.Date;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 灯火广告操作日志分页查询
 *
 * @author auto create
 * @since 1.0, 2026-11-03 09:58:01
 */
public class AlipayDataDataserviceAdOperatelogBatchqueryModel extends AlipayObject {

	private static final long serialVersionUID = 8571838535177549566L;

	/**
	 * 结束时间。和开始时间不能相差超过7天
	 */
	@ApiField("end_date")
	private Date endDate;

	/**
	 * 操作来源。如常规、广告助手等
	 */
	@ApiField("operate_source")
	private String operateSource;

	/**
	 * 操作员工类型。如主账号等
	 */
	@ApiField("operation_staff_type")
	private String operationStaffType;

	/**
	 * 操作目标。如计划、单元、创意等
	 */
	@ApiField("operation_target")
	private String operationTarget;

	/**
	 * 操作类型。如新建、更新等
	 */
	@ApiField("operation_type")
	private String operationType;

	/**
	 * 页码
	 */
	@ApiField("page_num")
	private Long pageNum;

	/**
	 * 分页大小
	 */
	@ApiField("page_size")
	private Long pageSize;

	/**
	 * 商家ID
	 */
	@ApiField("principal_id")
	private Long principalId;

	/**
	 * 商家标识
	 */
	@ApiField("principal_tag")
	private String principalTag;

	/**
	 * 开始时间。和结束时间不能相差超过7天
	 */
	@ApiField("start_date")
	private Date startDate;

	/**
	 * 操作目标ID。如计划ID、单元ID等
	 */
	@ApiField("target_id")
	private String targetId;

	public Date getEndDate() {
		return this.endDate;
	}
	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	public String getOperateSource() {
		return this.operateSource;
	}
	public void setOperateSource(String operateSource) {
		this.operateSource = operateSource;
	}

	public String getOperationStaffType() {
		return this.operationStaffType;
	}
	public void setOperationStaffType(String operationStaffType) {
		this.operationStaffType = operationStaffType;
	}

	public String getOperationTarget() {
		return this.operationTarget;
	}
	public void setOperationTarget(String operationTarget) {
		this.operationTarget = operationTarget;
	}

	public String getOperationType() {
		return this.operationType;
	}
	public void setOperationType(String operationType) {
		this.operationType = operationType;
	}

	public Long getPageNum() {
		return this.pageNum;
	}
	public void setPageNum(Long pageNum) {
		this.pageNum = pageNum;
	}

	public Long getPageSize() {
		return this.pageSize;
	}
	public void setPageSize(Long pageSize) {
		this.pageSize = pageSize;
	}

	public Long getPrincipalId() {
		return this.principalId;
	}
	public void setPrincipalId(Long principalId) {
		this.principalId = principalId;
	}

	public String getPrincipalTag() {
		return this.principalTag;
	}
	public void setPrincipalTag(String principalTag) {
		this.principalTag = principalTag;
	}

	public Date getStartDate() {
		return this.startDate;
	}
	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public String getTargetId() {
		return this.targetId;
	}
	public void setTargetId(String targetId) {
		this.targetId = targetId;
	}

}
