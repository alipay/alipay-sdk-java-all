package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-11-20 10:48:57
 */
public class HittedRule extends AlipayObject {

	private static final long serialVersionUID = 8136299816617774388L;

	/**
	 * null
	 */
	@ApiListField("hit_words")
	@ApiField("string")
	private List<String> hitWords;

	/**
	 * 级别
	 */
	@ApiField("level")
	private String level;

	/**
	 * 结果提示
	 */
	@ApiField("result_tips")
	private String resultTips;

	/**
	 * 规则id
	 */
	@ApiField("rule_id")
	private String ruleId;

	/**
	 * 规则名称
	 */
	@ApiField("rule_name")
	private String ruleName;

	/**
	 * 文本内容
	 */
	@ApiField("text")
	private String text;

	/**
	 * 类型
	 */
	@ApiField("type")
	private String type;

	public List<String> getHitWords() {
		return this.hitWords;
	}
	public void setHitWords(List<String> hitWords) {
		this.hitWords = hitWords;
	}

	public String getLevel() {
		return this.level;
	}
	public void setLevel(String level) {
		this.level = level;
	}

	public String getResultTips() {
		return this.resultTips;
	}
	public void setResultTips(String resultTips) {
		this.resultTips = resultTips;
	}

	public String getRuleId() {
		return this.ruleId;
	}
	public void setRuleId(String ruleId) {
		this.ruleId = ruleId;
	}

	public String getRuleName() {
		return this.ruleName;
	}
	public void setRuleName(String ruleName) {
		this.ruleName = ruleName;
	}

	public String getText() {
		return this.text;
	}
	public void setText(String text) {
		this.text = text;
	}

	public String getType() {
		return this.type;
	}
	public void setType(String type) {
		this.type = type;
	}

}
