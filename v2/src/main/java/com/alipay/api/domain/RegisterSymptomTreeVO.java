package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 症状树
 *
 * @author auto create
 * @since 1.0, 2026-11-18 15:14:49
 */
public class RegisterSymptomTreeVO extends AlipayObject {

	private static final long serialVersionUID = 1697947135392838659L;

	/**
	 * null
	 */
	@ApiListField("children")
	@ApiField("register_symptom_tree_v_o_first")
	private List<RegisterSymptomTreeVOFirst> children;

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

	public List<RegisterSymptomTreeVOFirst> getChildren() {
		return this.children;
	}
	public void setChildren(List<RegisterSymptomTreeVOFirst> children) {
		this.children = children;
	}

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
