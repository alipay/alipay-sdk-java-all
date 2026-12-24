package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 学历图片信息
 *
 * @author auto create
 * @since 1.0, 2026-12-23 10:07:59
 */
public class OcrImage extends AlipayObject {

	private static final long serialVersionUID = 1321143341438861832L;

	/**
	 * 鉴权token，用于图片获取过程中的用户鉴权
	 */
	@ApiField("mass_token")
	private String massToken;

	/**
	 * 图片链接
	 */
	@ApiField("url")
	private String url;

	public String getMassToken() {
		return this.massToken;
	}
	public void setMassToken(String massToken) {
		this.massToken = massToken;
	}

	public String getUrl() {
		return this.url;
	}
	public void setUrl(String url) {
		this.url = url;
	}

}
