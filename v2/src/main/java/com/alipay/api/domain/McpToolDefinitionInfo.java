package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-11-17 10:57:58
 */
public class McpToolDefinitionInfo extends AlipayObject {

	private static final long serialVersionUID = 6483112878593397294L;

	/**
	 * 工具入参
	 */
	@ApiField("input_schema")
	private String inputSchema;

	/**
	 * 工具出参
	 */
	@ApiField("output_schema")
	private String outputSchema;

	/**
	 * 是否必选
	 */
	@ApiField("required")
	private Boolean required;

	/**
	 * 工具描述
	 */
	@ApiField("tool_desc")
	private String toolDesc;

	/**
	 * 工具展示名称
	 */
	@ApiField("tool_label")
	private String toolLabel;

	/**
	 * 工具英文名
	 */
	@ApiField("tool_name")
	private String toolName;

	public String getInputSchema() {
		return this.inputSchema;
	}
	public void setInputSchema(String inputSchema) {
		this.inputSchema = inputSchema;
	}

	public String getOutputSchema() {
		return this.outputSchema;
	}
	public void setOutputSchema(String outputSchema) {
		this.outputSchema = outputSchema;
	}

	public Boolean getRequired() {
		return this.required;
	}
	public void setRequired(Boolean required) {
		this.required = required;
	}

	public String getToolDesc() {
		return this.toolDesc;
	}
	public void setToolDesc(String toolDesc) {
		this.toolDesc = toolDesc;
	}

	public String getToolLabel() {
		return this.toolLabel;
	}
	public void setToolLabel(String toolLabel) {
		this.toolLabel = toolLabel;
	}

	public String getToolName() {
		return this.toolName;
	}
	public void setToolName(String toolName) {
		this.toolName = toolName;
	}

}
