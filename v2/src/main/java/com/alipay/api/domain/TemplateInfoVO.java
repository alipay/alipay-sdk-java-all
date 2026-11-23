package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 模板基础信息
 *
 * @author auto create
 * @since 1.0, 2026-11-17 10:57:58
 */
public class TemplateInfoVO extends AlipayObject {

	private static final long serialVersionUID = 3256521845297559774L;

	/**
	 * 介绍文档URL
	 */
	@ApiField("intro_url")
	private String introUrl;

	/**
	 * 模板编码
	 */
	@ApiField("template_code")
	private String templateCode;

	/**
	 * 模板描述
	 */
	@ApiField("template_desc")
	private String templateDesc;

	/**
	 * 模板md示例
	 */
	@ApiField("template_md")
	private String templateMd;

	/**
	 * 模板名称
	 */
	@ApiField("template_name")
	private String templateName;

	/**
	 * 模板版本
	 */
	@ApiField("template_version")
	private String templateVersion;

	public String getIntroUrl() {
		return this.introUrl;
	}
	public void setIntroUrl(String introUrl) {
		this.introUrl = introUrl;
	}

	public String getTemplateCode() {
		return this.templateCode;
	}
	public void setTemplateCode(String templateCode) {
		this.templateCode = templateCode;
	}

	public String getTemplateDesc() {
		return this.templateDesc;
	}
	public void setTemplateDesc(String templateDesc) {
		this.templateDesc = templateDesc;
	}

	public String getTemplateMd() {
		return this.templateMd;
	}
	public void setTemplateMd(String templateMd) {
		this.templateMd = templateMd;
	}

	public String getTemplateName() {
		return this.templateName;
	}
	public void setTemplateName(String templateName) {
		this.templateName = templateName;
	}

	public String getTemplateVersion() {
		return this.templateVersion;
	}
	public void setTemplateVersion(String templateVersion) {
		this.templateVersion = templateVersion;
	}

}
