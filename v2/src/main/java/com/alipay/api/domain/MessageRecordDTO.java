package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-11-13 14:23:03
 */
public class MessageRecordDTO extends AlipayObject {

	private static final long serialVersionUID = 5542286725541612975L;

	/**
	 * success、fail
消息推送成功 /消息推送失败
	 */
	@ApiField("send_result")
	private String sendResult;

	/**
	 * 用户传进来的消息唯一键
	 */
	@ApiField("uuid")
	private String uuid;

	public String getSendResult() {
		return this.sendResult;
	}
	public void setSendResult(String sendResult) {
		this.sendResult = sendResult;
	}

	public String getUuid() {
		return this.uuid;
	}
	public void setUuid(String uuid) {
		this.uuid = uuid;
	}

}
