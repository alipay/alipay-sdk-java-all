package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 对话历史
 *
 * @author auto create
 * @since 1.0, 2026-11-17 19:41:25
 */
public class PayTokenConversationHistory extends AlipayObject {

	private static final long serialVersionUID = 5688741836884837112L;

	/**
	 * 对话内容
	 */
	@ApiField("content")
	private String content;

	/**
	 * 对话时间
	 */
	@ApiField("create_time")
	private String createTime;

	/**
	 * 对话描述
	 */
	@ApiField("role")
	private String role;

	public String getContent() {
		return this.content;
	}
	public void setContent(String content) {
		this.content = content;
	}

	public String getCreateTime() {
		return this.createTime;
	}
	public void setCreateTime(String createTime) {
		this.createTime = createTime;
	}

	public String getRole() {
		return this.role;
	}
	public void setRole(String role) {
		this.role = role;
	}

}
