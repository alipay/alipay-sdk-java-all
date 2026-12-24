package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-12-21 09:58:01
 */
public class ContentCheckItem extends AlipayObject {

	private static final long serialVersionUID = 6768194962378327868L;

	/**
	 * 文本原文或 HTTPS 图片 URL，由 type 决定
	 */
	@ApiField("content")
	private String content;

	/**
	 * 内容审核的内容类型
	 */
	@ApiField("type")
	private String type;

	public String getContent() {
		return this.content;
	}
	public void setContent(String content) {
		this.content = content;
	}

	public String getType() {
		return this.type;
	}
	public void setType(String type) {
		this.type = type;
	}

}
