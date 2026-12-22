package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 宠物用户档案批量查询
 *
 * @author auto create
 * @since 1.0, 2026-12-18 17:48:06
 */
public class AlipayInsPetUserprofileBatchqueryModel extends AlipayObject {

	private static final long serialVersionUID = 2497381523361336962L;

	/**
	 * 支付宝的uid
	 */
	@ApiField("open_id")
	private String openId;

	/**
	 * 支付宝的uid
	 */
	@ApiField("user_id")
	private String userId;

	public String getOpenId() {
		return this.openId;
	}
	public void setOpenId(String openId) {
		this.openId = openId;
	}

	public String getUserId() {
		return this.userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}

}
