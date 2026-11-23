package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 中心化授权修改
 *
 * @author auto create
 * @since 1.0, 2026-10-29 14:03:00
 */
public class AlipayEbppInvoiceUserAuthModifyModel extends AlipayObject {

	private static final long serialVersionUID = 5713259359297695656L;

	/**
	 * 操作类型：AUTH 表示授权，AUTH_CANCEL 表示取消授权
	 */
	@ApiField("auth_action")
	private String authAction;

	/**
	 * 用于标记支付宝用户在应用下的唯一标识
	 */
	@ApiField("open_id")
	private String openId;

	/**
	 * 调用方来源业务标识，如外部发票 ID
	 */
	@ApiField("source_tag")
	private String sourceTag;

	/**
	 * 用户id
	 */
	@ApiField("user_id")
	private String userId;

	public String getAuthAction() {
		return this.authAction;
	}
	public void setAuthAction(String authAction) {
		this.authAction = authAction;
	}

	public String getOpenId() {
		return this.openId;
	}
	public void setOpenId(String openId) {
		this.openId = openId;
	}

	public String getSourceTag() {
		return this.sourceTag;
	}
	public void setSourceTag(String sourceTag) {
		this.sourceTag = sourceTag;
	}

	public String getUserId() {
		return this.userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}

}
