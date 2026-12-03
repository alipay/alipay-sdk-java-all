package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 联防联控指挥中心对话查询
 *
 * @author auto create
 * @since 1.0, 2026-11-04 17:02:40
 */
public class AlipaySecurityRiskRiskagentSessionQueryModel extends AlipayObject {

	private static final long serialVersionUID = 3585657699686619484L;

	/**
	 * createSession 返回的 session_id(灵矍 store.id)
	 */
	@ApiField("session_id")
	private String sessionId;

	public String getSessionId() {
		return this.sessionId;
	}
	public void setSessionId(String sessionId) {
		this.sessionId = sessionId;
	}

}
