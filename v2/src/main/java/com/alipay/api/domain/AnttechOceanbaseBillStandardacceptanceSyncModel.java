package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 计财对外账单标准化受理数据同步
 *
 * @author auto create
 * @since 1.0, 2026-09-21 14:14:46
 */
public class AnttechOceanbaseBillStandardacceptanceSyncModel extends AlipayObject {

	private static final long serialVersionUID = 5674812363434627816L;

	/**
	 * 计财账单受理请求入参，支持批量list写入，strategyIdentity需要和OB计财系统约定，idempotentKey作为幂等键，保证不会重复，重复幂等会被拒绝，额外的扩展信息properties通过json的方式传入
	 */
	@ApiListField("obf_bill_acceptance_request")
	@ApiField("obf_bill_standard_acceptance_request")
	private List<ObfBillStandardAcceptanceRequest> obfBillAcceptanceRequest;

	public List<ObfBillStandardAcceptanceRequest> getObfBillAcceptanceRequest() {
		return this.obfBillAcceptanceRequest;
	}
	public void setObfBillAcceptanceRequest(List<ObfBillStandardAcceptanceRequest> obfBillAcceptanceRequest) {
		this.obfBillAcceptanceRequest = obfBillAcceptanceRequest;
	}

}
