package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 风险检测明细
 *
 * @author auto create
 * @since 1.0, 2026-11-02 20:14:43
 */
public class SocialRiskDetail extends AlipayObject {

	private static final long serialVersionUID = 6124124695342681142L;

	/**
	 * 风险数量
	 */
	@ApiField("count")
	private Long count;

	/**
	 * 淘汰结论
	 */
	@ApiField("elimination_rule_result")
	private String eliminationRuleResult;

	/**
	 * 是否存在该风险
	 */
	@ApiField("has")
	private Boolean has;

	/**
	 * 风险名称
	 */
	@ApiField("name")
	private String name;

	public Long getCount() {
		return this.count;
	}
	public void setCount(Long count) {
		this.count = count;
	}

	public String getEliminationRuleResult() {
		return this.eliminationRuleResult;
	}
	public void setEliminationRuleResult(String eliminationRuleResult) {
		this.eliminationRuleResult = eliminationRuleResult;
	}

	public Boolean getHas() {
		return this.has;
	}
	public void setHas(Boolean has) {
		this.has = has;
	}

	public String getName() {
		return this.name;
	}
	public void setName(String name) {
		this.name = name;
	}

}
