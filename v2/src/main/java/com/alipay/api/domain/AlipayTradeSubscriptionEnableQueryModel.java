package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 订阅功能开通申请查询
 *
 * @author auto create
 * @since 1.0, 2026-12-01 20:07:58
 */
public class AlipayTradeSubscriptionEnableQueryModel extends AlipayObject {

	private static final long serialVersionUID = 8266894227424935155L;

	/**
	 * 开通申请接口返回的申请 ID。与out_request_no二选一。
	 */
	@ApiField("apply_id")
	private String applyId;

	/**
	 * 开通申请使用的外部流水号。与apply_id二选一。
	 */
	@ApiField("out_request_no")
	private String outRequestNo;

	public String getApplyId() {
		return this.applyId;
	}
	public void setApplyId(String applyId) {
		this.applyId = applyId;
	}

	public String getOutRequestNo() {
		return this.outRequestNo;
	}
	public void setOutRequestNo(String outRequestNo) {
		this.outRequestNo = outRequestNo;
	}

}
