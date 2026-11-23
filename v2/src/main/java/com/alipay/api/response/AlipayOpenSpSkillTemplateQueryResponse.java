package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.GlobalParam;
import com.alipay.api.domain.McpToolDefinitionInfo;
import com.alipay.api.domain.TemplateInfoVO;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.open.sp.skill.template.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-17 10:57:58
 */
public class AlipayOpenSpSkillTemplateQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 4832787695557476182L;

	/** 
	 * null
	 */
	@ApiListField("global_param_list")
	@ApiField("global_param")
	private List<GlobalParam> globalParamList;

	/** 
	 * null
	 */
	@ApiListField("mcp_tool_list")
	@ApiField("mcp_tool_definition_info")
	private List<McpToolDefinitionInfo> mcpToolList;

	/** 
	 * null
	 */
	@ApiListField("preset_query_list")
	@ApiField("string")
	private List<String> presetQueryList;

	/** 
	 * 模板基础信息
	 */
	@ApiField("template_info")
	private TemplateInfoVO templateInfo;

	public void setGlobalParamList(List<GlobalParam> globalParamList) {
		this.globalParamList = globalParamList;
	}
	public List<GlobalParam> getGlobalParamList( ) {
		return this.globalParamList;
	}

	public void setMcpToolList(List<McpToolDefinitionInfo> mcpToolList) {
		this.mcpToolList = mcpToolList;
	}
	public List<McpToolDefinitionInfo> getMcpToolList( ) {
		return this.mcpToolList;
	}

	public void setPresetQueryList(List<String> presetQueryList) {
		this.presetQueryList = presetQueryList;
	}
	public List<String> getPresetQueryList( ) {
		return this.presetQueryList;
	}

	public void setTemplateInfo(TemplateInfoVO templateInfo) {
		this.templateInfo = templateInfo;
	}
	public TemplateInfoVO getTemplateInfo( ) {
		return this.templateInfo;
	}

}
