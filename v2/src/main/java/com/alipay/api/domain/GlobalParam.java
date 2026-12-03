package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-11-17 10:57:58
 */
public class GlobalParam extends AlipayObject {

	private static final long serialVersionUID = 6612621597948922359L;

	/**
	 * 描述
	 */
	@ApiField("description")
	private String description;

	/**
	 * 示例
	 */
	@ApiField("example")
	private String example;

	/**
	 * 最大长度
	 */
	@ApiField("max_length")
	private Long maxLength;

	/**
	 * 参数名称
	 */
	@ApiField("param_name")
	private String paramName;

	/**
	 * 参数类型
	 */
	@ApiField("param_type")
	private String paramType;

	/**
	 * 参数值类型
	 */
	@ApiField("param_value_type")
	private String paramValueType;

	/**
	 * 是否必填
	 */
	@ApiField("required")
	private Boolean required;

	public String getDescription() {
		return this.description;
	}
	public void setDescription(String description) {
		this.description = description;
	}

	public String getExample() {
		return this.example;
	}
	public void setExample(String example) {
		this.example = example;
	}

	public Long getMaxLength() {
		return this.maxLength;
	}
	public void setMaxLength(Long maxLength) {
		this.maxLength = maxLength;
	}

	public String getParamName() {
		return this.paramName;
	}
	public void setParamName(String paramName) {
		this.paramName = paramName;
	}

	public String getParamType() {
		return this.paramType;
	}
	public void setParamType(String paramType) {
		this.paramType = paramType;
	}

	public String getParamValueType() {
		return this.paramValueType;
	}
	public void setParamValueType(String paramValueType) {
		this.paramValueType = paramValueType;
	}

	public Boolean getRequired() {
		return this.required;
	}
	public void setRequired(Boolean required) {
		this.required = required;
	}

}
