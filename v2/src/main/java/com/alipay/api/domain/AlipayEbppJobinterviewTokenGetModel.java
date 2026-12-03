package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 面试报告访问凭证获取
 *
 * @author auto create
 * @since 1.0, 2026-11-06 21:47:59
 */
public class AlipayEbppJobinterviewTokenGetModel extends AlipayObject {

	private static final long serialVersionUID = 4899857578479186348L;

	/**
	 * candidate_id 为可选参数，用于限定 token 的访问范围。传入时，token 仅可访问指定候选人的面试报告；未传入时，token 可访问当前租户下所有候选人的面试报告。建议传入该参数，遵循最小权限原则。
	 */
	@ApiField("candidate_id")
	private String candidateId;

	/**
	 * 供应商接入租户唯一标识,由平台分配,所有接口一致透传
	 */
	@ApiField("tenant_id")
	private String tenantId;

	public String getCandidateId() {
		return this.candidateId;
	}
	public void setCandidateId(String candidateId) {
		this.candidateId = candidateId;
	}

	public String getTenantId() {
		return this.tenantId;
	}
	public void setTenantId(String tenantId) {
		this.tenantId = tenantId;
	}

}
