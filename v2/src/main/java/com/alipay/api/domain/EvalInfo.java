package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 评测集
 *
 * @author auto create
 * @since 1.0, 2026-11-17 10:57:58
 */
public class EvalInfo extends AlipayObject {

	private static final long serialVersionUID = 3872388678349736359L;

	/**
	 * null
	 */
	@ApiListField("custom_queries")
	@ApiField("string")
	private List<String> customQueries;

	/**
	 * 评测集描述
	 */
	@ApiField("eval_desc")
	private String evalDesc;

	/**
	 * 评测集名称
	 */
	@ApiField("eval_name")
	private String evalName;

	/**
	 * null
	 */
	@ApiListField("preset_queries")
	@ApiField("string")
	private List<String> presetQueries;

	public List<String> getCustomQueries() {
		return this.customQueries;
	}
	public void setCustomQueries(List<String> customQueries) {
		this.customQueries = customQueries;
	}

	public String getEvalDesc() {
		return this.evalDesc;
	}
	public void setEvalDesc(String evalDesc) {
		this.evalDesc = evalDesc;
	}

	public String getEvalName() {
		return this.evalName;
	}
	public void setEvalName(String evalName) {
		this.evalName = evalName;
	}

	public List<String> getPresetQueries() {
		return this.presetQueries;
	}
	public void setPresetQueries(List<String> presetQueries) {
		this.presetQueries = presetQueries;
	}

}
