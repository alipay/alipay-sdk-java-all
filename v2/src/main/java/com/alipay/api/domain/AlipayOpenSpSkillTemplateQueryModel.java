package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 查询已生效模板详情
 *
 * @author auto create
 * @since 1.0, 2026-11-17 10:57:58
 */
public class AlipayOpenSpSkillTemplateQueryModel extends AlipayObject {

	private static final long serialVersionUID = 6182226469347163468L;

	/**
	 * 行业模板code
	 */
	@ApiField("template_code")
	private String templateCode;

	public String getTemplateCode() {
		return this.templateCode;
	}
	public void setTemplateCode(String templateCode) {
		this.templateCode = templateCode;
	}

}
