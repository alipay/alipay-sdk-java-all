package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 委托支付token取消
 *
 * @author auto create
 * @since 1.0, 2026-11-17 19:41:24
 */
public class AlipayAipayDelegationPaytokenCancelModel extends AlipayObject {

	private static final long serialVersionUID = 6354732841183348652L;

	/**
	 * 智能体唯一标识，须与Token绑定的父委托所属智能体一致。
	 */
	@ApiField("agent_id")
	private String agentId;

	/**
	 * 基于Token推进支付的实际商户支付宝PID，须与申请Token时绑定的merchant_pid一致。
	 */
	@ApiField("merchant_pid")
	private String merchantPid;

	/**
	 * 委托支付token申请接口返回的凭证，用于取消单个DPT。NORMAL状态可取消，重复取消幂等成功；FINISH状态不允许取消。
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
