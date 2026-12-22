package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 兑换品绑定信息查询
 *
 * @author auto create
 * @since 1.0, 2026-12-07 17:08:00
 */
public class AlipayCommerceExchangeBindQueryModel extends AlipayObject {

	private static final long serialVersionUID = 8468426368262778484L;

	/**
	 * 用户完整的 11 位中国大陆手机号，不支持模糊匹配
	 */
	@ApiField("mobile")
	private String mobile;

	public String getMobile() {
		return this.mobile;
	}
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

}
