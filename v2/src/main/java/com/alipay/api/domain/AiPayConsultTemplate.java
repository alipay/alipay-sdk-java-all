package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 组件模板
 *
 * @author auto create
 * @since 1.0, 2026-11-17 15:17:58
 */
public class AiPayConsultTemplate extends AlipayObject {

	private static final long serialVersionUID = 1658314334748664772L;

	/**
	 * 模板内容及元数据
	 */
	@ApiField("tpl")
	private AiPayTemplateData tpl;

	/**
	 * 组件模板标识
	 */
	@ApiField("tpl_id")
	private String tplId;

	public AiPayTemplateData getTpl() {
		return this.tpl;
	}
	public void setTpl(AiPayTemplateData tpl) {
		this.tpl = tpl;
	}

	public String getTplId() {
		return this.tplId;
	}
	public void setTplId(String tplId) {
		this.tplId = tplId;
	}

}
