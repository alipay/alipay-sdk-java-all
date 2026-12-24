package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 标签命中查询
 *
 * @author auto create
 * @since 1.0, 2026-12-24 15:33:54
 */
public class AlipayCommerceTransportPaymentLabelQueryModel extends AlipayObject {

	private static final long serialVersionUID = 6239613343844535821L;

	/**
	 * 标签类型枚举(单查)，与 label_types 均为可选，只传label_type时返回单个结果，两者都传时以 label_type 为准走单查，两者都不传默认查有权限的所有标签
	 */
	@ApiField("label_type")
	private String labelType;

	/**
	 * null
	 */
	@ApiListField("label_types")
	@ApiField("string")
	private List<String> labelTypes;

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

	public List<String> getLabelTypes() {
		return this.labelTypes;
	}
	public void setLabelTypes(List<String> labelTypes) {
		this.labelTypes = labelTypes;
	}

	public String getTargetUid() {
		return this.targetUid;
	}
	public void setTargetUid(String targetUid) {
		this.targetUid = targetUid;
	}

}
