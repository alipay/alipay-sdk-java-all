package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 渠道分发状态列表
 *
 * @author auto create
 * @since 1.0, 2026-11-27 09:44:01
 */
public class ChannelShelfStatusInfo extends AlipayObject {

	private static final long serialVersionUID = 7675636176768893291L;

	/**
	 * CCID，该渠道的短剧标识
	 */
	@ApiField("cc_id")
	private String ccId;

	/**
	 * 渠道：0 商家小程序；1 生活号；
	 */
	@ApiField("channel")
	private String channel;

	/**
	 * 生活号 id
	 */
	@ApiField("public_id")
	private String publicId;

	/**
	 * 状态：0 已发布（已上架）；1 审核中；2 审核失败；4 已下架
	 */
	@ApiField("status")
	private String status;

	public String getCcId() {
		return this.ccId;
	}
	public void setCcId(String ccId) {
		this.ccId = ccId;
	}

	public String getChannel() {
		return this.channel;
	}
	public void setChannel(String channel) {
		this.channel = channel;
	}

	public String getPublicId() {
		return this.publicId;
	}
	public void setPublicId(String publicId) {
		this.publicId = publicId;
	}

	public String getStatus() {
		return this.status;
	}
	public void setStatus(String status) {
		this.status = status;
	}

}
