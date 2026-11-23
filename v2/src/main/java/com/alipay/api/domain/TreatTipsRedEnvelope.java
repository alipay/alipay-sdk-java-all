package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 挂号就医提示红包信息
 *
 * @author auto create
 * @since 1.0, 2026-11-20 18:44:51
 */
public class TreatTipsRedEnvelope extends AlipayObject {

	private static final long serialVersionUID = 1188371932371915498L;

	/**
	 * 文案
	 */
	@ApiField("text")
	private String text;

	/**
	 * 跳转链接
	 */
	@ApiField("url")
	private String url;

	public String getText() {
		return this.text;
	}
	public void setText(String text) {
		this.text = text;
	}

	public String getUrl() {
		return this.url;
	}
	public void setUrl(String url) {
		this.url = url;
	}

}
