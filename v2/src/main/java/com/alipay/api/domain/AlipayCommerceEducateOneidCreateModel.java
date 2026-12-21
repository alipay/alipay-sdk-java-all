package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * oneid创建
 *
 * @author auto create
 * @since 1.0, 2026-12-09 13:37:06
 */
public class AlipayCommerceEducateOneidCreateModel extends AlipayObject {

	private static final long serialVersionUID = 1834932563644551893L;

	/**
	 * 该参数用于指定需要哈希的信息
	 */
	@ApiListField("hash_fields")
	@ApiField("string")
	private List<String> hashFields;

	/**
	 * 用于标记支付宝用户在应用下的唯一标识
	 */
	@ApiField("open_id")
	private String openId;

	/**
	 * 支付宝用户的userId。
	 */
	@ApiField("user_id")
	private String userId;

	public List<String> getHashFields() {
		return this.hashFields;
	}
	public void setHashFields(List<String> hashFields) {
		this.hashFields = hashFields;
	}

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
