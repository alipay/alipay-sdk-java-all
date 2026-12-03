package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 委托支付token查询
 *
 * @author auto create
 * @since 1.0, 2026-11-17 19:47:59
 */
public class AlipayAipayDelegationPaytokenQueryModel extends AlipayObject {

	private static final long serialVersionUID = 1596367546633644516L;

	/**
	 * 智能体唯一标识，须与Token绑定的父委托所属智能体一致。
	 */
	@ApiField("agent_id")
	private String agentId;

	/**
	 * 基于token推进支付的实际调用方
	 */
	@ApiField("merchant_pid")
	private String merchantPid;

	/**
	 * 委托支付token申请接口返回的凭证，用于查询其绑定信息、状态及有效截止时间。
	 */
	@ApiField("pay_token")
	private String payToken;

	public String getAgentId() {
		return this.agentId;
	}
	public void setAgentId(String agentId) {
		this.agentId = agentId;
	}

	public String getMerchantPid() {
		return this.merchantPid;
	}
	public void setMerchantPid(String merchantPid) {
		this.merchantPid = merchantPid;
	}

	public String getPayToken() {
		return this.payToken;
	}
	public void setPayToken(String payToken) {
		this.payToken = payToken;
	}

}
