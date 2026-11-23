package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 复杂类型第六个，嵌套复杂类型
 *
 * @author auto create
 * @since 1.0, 2026-11-09 14:25:38
 */
public class RainyComplexTypesTheSixth extends AlipayObject {

	private static final long serialVersionUID = 2197611596171479988L;

	/**
	 * 引用第四个复杂类型
	 */
	@ApiField("complextype_01")
	private RainyComplexTypesTheFourth complextype01;

	public RainyComplexTypesTheFourth getComplextype01() {
		return this.complextype01;
	}
	public void setComplextype01(RainyComplexTypesTheFourth complextype01) {
		this.complextype01 = complextype01;
	}

}
