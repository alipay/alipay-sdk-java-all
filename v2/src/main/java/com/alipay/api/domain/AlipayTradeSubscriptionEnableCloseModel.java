package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 订阅功能开通申请关闭
 *
 * @author auto create
 * @since 1.0, 2026-11-26 10:53:03
 */
public class AlipayTradeSubscriptionEnableCloseModel extends AlipayObject {

	private static final long serialVersionUID = 8883469152688994714L;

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
