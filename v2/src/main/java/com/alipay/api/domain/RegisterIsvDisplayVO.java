package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * isv展示信息
 *
 * @author auto create
 * @since 1.0, 2026-11-18 15:17:57
 */
public class RegisterIsvDisplayVO extends AlipayObject {

	private static final long serialVersionUID = 4791289135942573863L;

	/**
	 * 端样式要求，默认传column
	 */
	@ApiField("layout")
	private String layout;

	/**
	 * ISV链接
	 */
	@ApiField("link")
	private String link;

	/**
	 * ISV头像
	 */
	@ApiField("logo")
	private String logo;

	/**
	 * null
	 */
	@ApiListField("tags")
	@ApiField("string")
	private List<String> tags;

	/**
	 * ISV名称
	 */
	@ApiField("title")
	private String title;

	public String getLayout() {
		return this.layout;
	}
	public void setLayout(String layout) {
		this.layout = layout;
	}

	public String getLink() {
		return this.link;
	}
	public void setLink(String link) {
		this.link = link;
	}

	public String getLogo() {
		return this.logo;
	}
	public void setLogo(String logo) {
		this.logo = logo;
	}

	public List<String> getTags() {
		return this.tags;
	}
	public void setTags(List<String> tags) {
		this.tags = tags;
	}

	public String getTitle() {
		return this.title;
	}
	public void setTitle(String title) {
		this.title = title;
	}

}
