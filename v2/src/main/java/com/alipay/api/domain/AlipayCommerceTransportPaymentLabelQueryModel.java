package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 标签命中查询
 *
 * @author auto create
 * @since 1.0, 2026-11-16 14:32:59
 */
public class AlipayCommerceTransportPaymentLabelQueryModel extends AlipayObject {

	private static final long serialVersionUID = 8546574179773552554L;

	/**
	 * 标签类型枚举,本期固定 LOW_PAYMENT(低支付力人群)
	 */
	@ApiField("label_type")
	private String labelType;

	/**
	 * 目标支付宝用户 UID(2088 开头),商户发起查询的目标用户;需多用户时由调用方循环调用
	 */
	@ApiField("target_uid")
	private String targetUid;

	public String getLabelType() {
		return this.labelType;
	}
	public void setLabelType(String labelType) {
		this.labelType = labelType;
	}

	public String getTargetUid() {
		return this.targetUid;
	}
	public void setTargetUid(String targetUid) {
		this.targetUid = targetUid;
	}

}
