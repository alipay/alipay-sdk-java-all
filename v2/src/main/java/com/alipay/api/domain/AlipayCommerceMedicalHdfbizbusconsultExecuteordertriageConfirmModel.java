package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 执行单分诊通过
 *
 * @author auto create
 * @since 1.0, 2026-12-04 15:33:00
 */
public class AlipayCommerceMedicalHdfbizbusconsultExecuteordertriageConfirmModel extends AlipayObject {

	private static final long serialVersionUID = 1694692342947472949L;

	/**
	 * 执行单id
	 */
	@ApiField("execute_order_id")
	private String executeOrderId;

	/**
	 * 审核员id
	 */
	@ApiField("inspector_id")
	private String inspectorId;

	/**
	 * 审核员姓名
	 */
	@ApiField("inspector_name")
	private String inspectorName;

	/**
	 * 执行流程key
	 */
	@ApiField("service_flow_type")
	private String serviceFlowType;

	/**
	 * 来源组合id
	 */
	@ApiField("source_combination_id")
	private String sourceCombinationId;

	public String getExecuteOrderId() {
		return this.executeOrderId;
	}
	public void setExecuteOrderId(String executeOrderId) {
		this.executeOrderId = executeOrderId;
	}

	public String getInspectorId() {
		return this.inspectorId;
	}
	public void setInspectorId(String inspectorId) {
		this.inspectorId = inspectorId;
	}

	public String getInspectorName() {
		return this.inspectorName;
	}
	public void setInspectorName(String inspectorName) {
		this.inspectorName = inspectorName;
	}

	public String getServiceFlowType() {
		return this.serviceFlowType;
	}
	public void setServiceFlowType(String serviceFlowType) {
		this.serviceFlowType = serviceFlowType;
	}

	public String getSourceCombinationId() {
		return this.sourceCombinationId;
	}
	public void setSourceCombinationId(String sourceCombinationId) {
		this.sourceCombinationId = sourceCombinationId;
	}

}
