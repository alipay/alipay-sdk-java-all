package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 服务商代商户SKILL信息修改
 *
 * @author auto create
 * @since 1.0, 2026-11-20 13:42:55
 */
public class AlipayOpenSpSkillInfoModifyModel extends AlipayObject {

	private static final long serialVersionUID = 1543623391741745592L;

	/**
	 * SKILL能力编码code
	 */
	@ApiField("ability_code")
	private String abilityCode;

	/**
	 * null
	 */
	@ApiListField("config_param_list")
	@ApiField("config_param")
	private List<ConfigParam> configParamList;

	/**
	 * null
	 */
	@ApiListField("mcp_rel_list")
	@ApiField("mcp_rel")
	private List<McpRel> mcpRelList;

	/**
	 * SKILL中文名称，仅支持中文、英文、数字、下划线、连字符
	 */
	@ApiField("skill_chinese_name")
	private String skillChineseName;

	/**
	 * SKILL描述
	 */
	@ApiField("skill_desc")
	private String skillDesc;

	/**
	 * 只支持.zip 格式，大小不超过50MB。使用 alipay.open.file.upload接口上传图片获取的file_id。
	 */
	@ApiField("skill_file")
	private String skillFile;

	/**
	 * 支持 PNG、JPG、SVG 格式，大小 ≤ 1MB，建议 1:1，至少 128×128。使用 alipay.open.file.upload接口上传图片获取的file_id。
	 */
	@ApiField("skill_logo_pic")
	private String skillLogoPic;

	/**
	 * null
	 */
	@ApiListField("support_merchant_type_list")
	@ApiField("string")
	private List<String> supportMerchantTypeList;

	/**
	 * 模板 code
	 */
	@ApiField("template_code")
	private String templateCode;

	/**
	 * 模版版本
	 */
	@ApiField("template_version")
	private String templateVersion;

	public String getAbilityCode() {
		return this.abilityCode;
	}
	public void setAbilityCode(String abilityCode) {
		this.abilityCode = abilityCode;
	}

	public List<ConfigParam> getConfigParamList() {
		return this.configParamList;
	}
	public void setConfigParamList(List<ConfigParam> configParamList) {
		this.configParamList = configParamList;
	}

	public List<McpRel> getMcpRelList() {
		return this.mcpRelList;
	}
	public void setMcpRelList(List<McpRel> mcpRelList) {
		this.mcpRelList = mcpRelList;
	}

	public String getSkillChineseName() {
		return this.skillChineseName;
	}
	public void setSkillChineseName(String skillChineseName) {
		this.skillChineseName = skillChineseName;
	}

	public String getSkillDesc() {
		return this.skillDesc;
	}
	public void setSkillDesc(String skillDesc) {
		this.skillDesc = skillDesc;
	}

	public String getSkillFile() {
		return this.skillFile;
	}
	public void setSkillFile(String skillFile) {
		this.skillFile = skillFile;
	}

	public String getSkillLogoPic() {
		return this.skillLogoPic;
	}
	public void setSkillLogoPic(String skillLogoPic) {
		this.skillLogoPic = skillLogoPic;
	}

	public List<String> getSupportMerchantTypeList() {
		return this.supportMerchantTypeList;
	}
	public void setSupportMerchantTypeList(List<String> supportMerchantTypeList) {
		this.supportMerchantTypeList = supportMerchantTypeList;
	}

	public String getTemplateCode() {
		return this.templateCode;
	}
	public void setTemplateCode(String templateCode) {
		this.templateCode = templateCode;
	}

	public String getTemplateVersion() {
		return this.templateVersion;
	}
	public void setTemplateVersion(String templateVersion) {
		this.templateVersion = templateVersion;
	}

}
