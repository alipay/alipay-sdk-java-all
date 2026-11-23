package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 服务商代商户创建SKILL
 *
 * @author auto create
 * @since 1.0, 2026-11-20 13:42:55
 */
public class AlipayOpenSpSkillCreateModel extends AlipayObject {

	private static final long serialVersionUID = 6555277462283481666L;

	/**
	 * 商户支付宝账号
	 */
	@ApiField("account")
	private String account;

	/**
	 * 营业执照号
	 */
	@ApiField("business_license_code")
	private String businessLicenseCode;

	/**
	 * 营业执照名称
	 */
	@ApiField("business_license_name")
	private String businessLicenseName;

	/**
	 * null
	 */
	@ApiListField("config_param_list")
	@ApiField("config_param")
	private List<ConfigParam> configParamList;

	/**
	 * 商家法人名称
	 */
	@ApiField("legal_person_name")
	private String legalPersonName;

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
	 * SKILL英文名称，须以小写字母开头且不以连字符开头/结尾
	 */
	@ApiField("skill_english_name")
	private String skillEnglishName;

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

	public String getAccount() {
		return this.account;
	}
	public void setAccount(String account) {
		this.account = account;
	}

	public String getBusinessLicenseCode() {
		return this.businessLicenseCode;
	}
	public void setBusinessLicenseCode(String businessLicenseCode) {
		this.businessLicenseCode = businessLicenseCode;
	}

	public String getBusinessLicenseName() {
		return this.businessLicenseName;
	}
	public void setBusinessLicenseName(String businessLicenseName) {
		this.businessLicenseName = businessLicenseName;
	}

	public List<ConfigParam> getConfigParamList() {
		return this.configParamList;
	}
	public void setConfigParamList(List<ConfigParam> configParamList) {
		this.configParamList = configParamList;
	}

	public String getLegalPersonName() {
		return this.legalPersonName;
	}
	public void setLegalPersonName(String legalPersonName) {
		this.legalPersonName = legalPersonName;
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

	public String getSkillEnglishName() {
		return this.skillEnglishName;
	}
	public void setSkillEnglishName(String skillEnglishName) {
		this.skillEnglishName = skillEnglishName;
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
