package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 复杂类型接口引用01
 *
 * @author auto create
 * @since 1.0, 2026-11-09 14:28:01
 */
public class AlipayDataDataserviceComplextypetestfirstRainystestQueryModel extends AlipayObject {

	private static final long serialVersionUID = 7858568589462554471L;

	/**
	 * 引用嵌套复杂类型
	 */
	@ApiField("demo_case")
	private RainyComplexTypesTheSixth demoCase;

	public RainyComplexTypesTheSixth getDemoCase() {
		return this.demoCase;
	}
	public void setDemoCase(RainyComplexTypesTheSixth demoCase) {
		this.demoCase = demoCase;
	}

}
