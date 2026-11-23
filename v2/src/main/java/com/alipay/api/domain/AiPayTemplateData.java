package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 模板内容及元数据
 *
 * @author auto create
 * @since 1.0, 2026-11-17 15:17:58
 */
public class AiPayTemplateData extends AlipayObject {

	private static final long serialVersionUID = 5599671998297517586L;

	/**
	 * 模板内容
	 */
	@ApiField("data")
	private String data;

	/**
	 * 模板发布版本
	 */
	@ApiField("publish_version")
	private String publishVersion;

	/**
	 * 模板内容校验值
	 */
	@ApiField("tpl_hash")
	private String tplHash;

	/**
	 * 模板资源地址
	 */
	@ApiField("tpl_url")
	private String tplUrl;

	/**
	 * 模板协议版本
	 */
	@ApiField("tpl_version")
	private String tplVersion;

	public String getData() {
		return this.data;
	}
	public void setData(String data) {
		this.data = data;
	}

	public String getPublishVersion() {
		return this.publishVersion;
	}
	public void setPublishVersion(String publishVersion) {
		this.publishVersion = publishVersion;
	}

	public String getTplHash() {
		return this.tplHash;
	}
	public void setTplHash(String tplHash) {
		this.tplHash = tplHash;
	}

	public String getTplUrl() {
		return this.tplUrl;
	}
	public void setTplUrl(String tplUrl) {
		this.tplUrl = tplUrl;
	}

	public String getTplVersion() {
		return this.tplVersion;
	}
	public void setTplVersion(String tplVersion) {
		this.tplVersion = tplVersion;
	}

}
