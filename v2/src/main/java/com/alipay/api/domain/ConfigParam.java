package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-11-20 13:42:55
 */
public class ConfigParam extends AlipayObject {

	private static final long serialVersionUID = 6262746688838522475L;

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
	 * 参数值
	 */
	@ApiField("param_value")
	private String paramValue;

	/**
	 * 参数值类型
	 */
	@ApiField("param_value_type")
	private String paramValueType;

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

	public String getParamValue() {
		return this.paramValue;
	}
	public void setParamValue(String paramValue) {
		this.paramValue = paramValue;
	}

	public String getParamValueType() {
		return this.paramValueType;
	}
	public void setParamValueType(String paramValueType) {
		this.paramValueType = paramValueType;
	}

}
