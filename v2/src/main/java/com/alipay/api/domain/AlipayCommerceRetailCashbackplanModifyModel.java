package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 分众返现活动投放计划状态推进
 *
 * @author auto create
 * @since 1.0, 2026-11-06 16:55:59
 */
public class AlipayCommerceRetailCashbackplanModifyModel extends AlipayObject {

	private static final long serialVersionUID = 2288992929314999967L;

	/**
	 * 投放计划ID
	 */
	@ApiField("delivery_plan_id")
	private String deliveryPlanId;

	/**
	 * 目标推送状态
	 */
	@ApiField("target_status")
	private String targetStatus;

	/**
	 * null
	 */
	@ApiListField("white_list_users")
	@ApiField("string")
	private List<String> whiteListUsers;

	public String getDeliveryPlanId() {
		return this.deliveryPlanId;
	}
	public void setDeliveryPlanId(String deliveryPlanId) {
		this.deliveryPlanId = deliveryPlanId;
	}

	public String getTargetStatus() {
		return this.targetStatus;
	}
	public void setTargetStatus(String targetStatus) {
		this.targetStatus = targetStatus;
	}

	public List<String> getWhiteListUsers() {
		return this.whiteListUsers;
	}
	public void setWhiteListUsers(List<String> whiteListUsers) {
		this.whiteListUsers = whiteListUsers;
	}

}
