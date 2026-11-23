package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 委托支付token申请
 *
 * @author auto create
 * @since 1.0, 2026-11-17 19:41:25
 */
public class AlipayAipayDelegationPaytokenApplyModel extends AlipayObject {

	private static final long serialVersionUID = 6144161774976968259L;

	/**
	 * 智能体唯一标识
	 */
	@ApiField("agent_id")
	private String agentId;

	/**
	 * 对话历史
	 */
	@ApiField("conversation_history")
	private PayTokenConversationHistory conversationHistory;

	/**
	 * 用户授权的委托任务唯一标识
	 */
	@ApiField("delegation_id")
	private String delegationId;

	/**
	 * 用户申请dpt的商户订单信息
	 */
	@ApiField("order_params")
	private OrderParams orderParams;

	public String getAgentId() {
		return this.agentId;
	}
	public void setAgentId(String agentId) {
		this.agentId = agentId;
	}

	public PayTokenConversationHistory getConversationHistory() {
		return this.conversationHistory;
	}
	public void setConversationHistory(PayTokenConversationHistory conversationHistory) {
		this.conversationHistory = conversationHistory;
	}

	public String getDelegationId() {
		return this.delegationId;
	}
	public void setDelegationId(String delegationId) {
		this.delegationId = delegationId;
	}

	public OrderParams getOrderParams() {
		return this.orderParams;
	}
	public void setOrderParams(OrderParams orderParams) {
		this.orderParams = orderParams;
	}

}
