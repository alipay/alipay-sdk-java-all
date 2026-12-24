package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.operation.shop.device.create response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-07 11:38:04
 */
public class AlipayCommerceOperationShopDeviceCreateResponse extends AlipayResponse {

	private static final long serialVersionUID = 6732729424861331169L;

	/** 
	 * 受理成功时返回，可用于问题排查和对账
	 */
	@ApiField("submission_no")
	private String submissionNo;

	public void setSubmissionNo(String submissionNo) {
		this.submissionNo = submissionNo;
	}
	public String getSubmissionNo( ) {
		return this.submissionNo;
	}

}
