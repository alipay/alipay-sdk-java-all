package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 先采后付垫资独立签约申请
 *
 * @author auto create
 * @since 1.0, 2026-11-26 17:08:00
 */
public class AlipayTradeCreditAgreementSignModel extends AlipayObject {

	private static final long serialVersionUID = 6729412321756983475L;

	/**
	 * 外部请求单号
	 */
	@ApiField("out_request_no")
	private String outRequestNo;

	/**
	 * 回跳地址，需要支付宝审批
	 */
	@ApiField("return_schema")
	private String returnSchema;

	/**
	 * 芝麻ID，由支付宝分配
	 */
	@ApiField("service_id")
	private String serviceId;

	public String getOutRequestNo() {
		return this.outRequestNo;
	}
	public void setOutRequestNo(String outRequestNo) {
		this.outRequestNo = outRequestNo;
	}

	public String getReturnSchema() {
		return this.returnSchema;
	}
	public void setReturnSchema(String returnSchema) {
		this.returnSchema = returnSchema;
	}

	public String getServiceId() {
		return this.serviceId;
	}
	public void setServiceId(String serviceId) {
		this.serviceId = serviceId;
	}

}
