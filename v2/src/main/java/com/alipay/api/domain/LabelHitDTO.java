package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-12-22 16:23:06
 */
public class LabelHitDTO extends AlipayObject {

	private static final long serialVersionUID = 1893491689165433243L;

	/**
	 * 是否命中该标签。true=命中;空/查无 fail-safe 一律 false
	 */
	@ApiField("hit_flag")
	private Boolean hitFlag;

	/**
	 * 标签类型:LOW_PAYMENT / RISK_CONTROL
	 */
	@ApiField("label_type")
	private String labelType;

	public Boolean getHitFlag() {
		return this.hitFlag;
	}
	public void setHitFlag(Boolean hitFlag) {
		this.hitFlag = hitFlag;
	}

	public String getLabelType() {
		return this.labelType;
	}
	public void setLabelType(String labelType) {
		this.labelType = labelType;
	}

}
