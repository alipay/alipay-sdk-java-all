package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 人群运营策略响应体
 *
 * @author auto create
 * @since 1.0, 2026-12-17 11:42:31
 */
public class CrowdMatchStrategyVO extends AlipayObject {

	private static final long serialVersionUID = 8764516965684431326L;

	/**
	 * 二充拉升
	 */
	@ApiField("conversion_goal")
	private String conversionGoal;

	/**
	 * 策略中文描述
	 */
	@ApiField("description")
	private String description;

	/**
	 * 策略名称（拼装规则：游戏名称-策略档位-策略描述）
	 */
	@ApiField("strategy_name")
	private String strategyName;

	/**
	 * 策略类型，包括礼包弹窗、弱券策略、强券策略三种，其取值分别为：GIFT_POPUP、VOUCHER_WEAK、VOUCHER_STRONG
	 */
	@ApiField("strategy_type")
	private String strategyType;

	/**
	 * 策略类型描述，包括礼包弹窗、弱卷策略、强卷策略
	 */
	@ApiField("strategy_type_desc")
	private String strategyTypeDesc;

	/**
	 * 策略绑定的礼包或者优惠卷价格(正整数)，单位元
	 */
	@ApiField("tier_amount")
	private Long tierAmount;

	public String getConversionGoal() {
		return this.conversionGoal;
	}
	public void setConversionGoal(String conversionGoal) {
		this.conversionGoal = conversionGoal;
	}

	public String getDescription() {
		return this.description;
	}
	public void setDescription(String description) {
		this.description = description;
	}

	public String getStrategyName() {
		return this.strategyName;
	}
	public void setStrategyName(String strategyName) {
		this.strategyName = strategyName;
	}

	public String getStrategyType() {
		return this.strategyType;
	}
	public void setStrategyType(String strategyType) {
		this.strategyType = strategyType;
	}

	public String getStrategyTypeDesc() {
		return this.strategyTypeDesc;
	}
	public void setStrategyTypeDesc(String strategyTypeDesc) {
		this.strategyTypeDesc = strategyTypeDesc;
	}

	public Long getTierAmount() {
		return this.tierAmount;
	}
	public void setTierAmount(Long tierAmount) {
		this.tierAmount = tierAmount;
	}

}
