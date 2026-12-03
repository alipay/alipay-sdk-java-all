package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 服务推荐字段值
 *
 * @author auto create
 * @since 1.0, 2026-11-03 11:34:14
 */
public class TransportServiceRecommendValue extends AlipayObject {

	private static final long serialVersionUID = 5553871329637653363L;

	/**
	 * 服务推荐值名称
	 */
	@ApiField("name")
	private String name;

	/**
	 * 服务推荐值内容
	 */
	@ApiField("value")
	private String value;

	public String getName() {
		return this.name;
	}
	public void setName(String name) {
		this.name = name;
	}

	public String getValue() {
		return this.value;
	}
	public void setValue(String value) {
		this.value = value;
	}

}
