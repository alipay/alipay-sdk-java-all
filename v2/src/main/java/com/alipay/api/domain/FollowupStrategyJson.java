package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 执行策略扩展变量，类型为 Map<String, String>，键和值均为字符串。具体支持的字段及其含义，参考子对象的值。
 *
 * @author auto create
 * @since 1.0, 2026-12-16 16:23:04
 */
public class FollowupStrategyJson extends AlipayObject {

	private static final long serialVersionUID = 2687789113636723534L;

	/**
	 * 外呼主叫号码
	 */
	@ApiField("caller_number")
	private String callerNumber;

	public String getCallerNumber() {
		return this.callerNumber;
	}
	public void setCallerNumber(String callerNumber) {
		this.callerNumber = callerNumber;
	}

}
