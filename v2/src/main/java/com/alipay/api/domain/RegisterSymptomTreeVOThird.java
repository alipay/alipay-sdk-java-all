package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 挂号症状
 *
 * @author auto create
 * @since 1.0, 2026-11-18 15:14:49
 */
public class RegisterSymptomTreeVOThird extends AlipayObject {

	private static final long serialVersionUID = 6372886458332614311L;

	/**
	 * 等级
	 */
	@ApiField("level")
	private Long level;

	/**
	 * 名称
	 */
	@ApiField("name")
	private String name;

	public Long getLevel() {
		return this.level;
	}
	public void setLevel(Long level) {
		this.level = level;
	}

	public String getName() {
		return this.name;
	}
	public void setName(String name) {
		this.name = name;
	}

}
