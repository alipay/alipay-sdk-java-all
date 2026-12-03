package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 查询收款申请单信息
 *
 * @author auto create
 * @since 1.0, 2026-11-06 14:24:03
 */
public class AlipayBossFncGfsettleprodPayrcvreceiveapplyQueryModel extends AlipayObject {

	private static final long serialVersionUID = 2649834342117417592L;

	/**
	 * 收款申请单查询入参
	 */
	@ApiField("payrcv_receive_apply_order")
	private PayrcvReceiveApplyOrder payrcvReceiveApplyOrder;

	public PayrcvReceiveApplyOrder getPayrcvReceiveApplyOrder() {
		return this.payrcvReceiveApplyOrder;
	}
	public void setPayrcvReceiveApplyOrder(PayrcvReceiveApplyOrder payrcvReceiveApplyOrder) {
		this.payrcvReceiveApplyOrder = payrcvReceiveApplyOrder;
	}

}
