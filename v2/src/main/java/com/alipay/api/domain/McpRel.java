package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-11-20 13:42:55
 */
public class McpRel extends AlipayObject {

	private static final long serialVersionUID = 6728412417295324386L;

	/**
	 * MCP能力编码
	 */
	@ApiField("mcp_ability_code")
	private String mcpAbilityCode;

	public String getMcpAbilityCode() {
		return this.mcpAbilityCode;
	}
	public void setMcpAbilityCode(String mcpAbilityCode) {
		this.mcpAbilityCode = mcpAbilityCode;
	}

}
