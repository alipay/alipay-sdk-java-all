package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-12-14 21:08:01
 */
public class EntrustAgreement extends AlipayObject {

	private static final long serialVersionUID = 5854891691583114286L;

	/**
	 * 用户授权页面展示的协议名称
	 */
	@ApiField("title")
	private String title;

	/**
	 * 用户点击协议名称后打开的协议详情地址
	 */
	@ApiField("url")
	private String url;

	public String getTitle() {
		return this.title;
	}
	public void setTitle(String title) {
		this.title = title;
	}

	public String getUrl() {
		return this.url;
	}
	public void setUrl(String url) {
		this.url = url;
	}

}
