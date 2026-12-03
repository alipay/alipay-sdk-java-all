package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 挂号症状
 *
 * @author auto create
 * @since 1.0, 2026-11-18 15:14:49
 */
public class RegisterSymptomTreeVOFirst extends AlipayObject {

	private static final long serialVersionUID = 4822437426941197154L;

	/**
	 * 子节点
	 */
	@ApiListField("children")
	@ApiField("register_symptom_tree_v_o_second")
	private List<RegisterSymptomTreeVOSecond> children;

	/**
	 * 等级
	 */
	@ApiField("level")
	private Long level;

	/**
	 * 部位
	 */
	@ApiField("name")
	private String name;

	public List<RegisterSymptomTreeVOSecond> getChildren() {
		return this.children;
	}
	public void setChildren(List<RegisterSymptomTreeVOSecond> children) {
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
