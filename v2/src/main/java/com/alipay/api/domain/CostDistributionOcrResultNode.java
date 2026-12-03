package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 成本分布图片识别结果
 *
 * @author auto create
 * @since 1.0, 2026-11-12 16:28:01
 */
public class CostDistributionOcrResultNode extends AlipayObject {

	private static final long serialVersionUID = 3127398664764778374L;

	/**
	 * 全部演员片酬占制作总成本比例（%），识别自图片中的总片酬占总投资比例
	 */
	@ApiField("actor_salary_ratio")
	private String actorSalaryRatio;

	/**
	 * 主要演员片酬占总片酬比例（%），识别自图片中的主要演员片酬占总片酬比例
	 */
	@ApiField("main_actor_salary_ratio")
	private String mainActorSalaryRatio;

	/**
	 * 制作费用（元），识别自图片中的总投资额
	 */
	@ApiField("playlet_production_cost")
	private String playletProductionCost;

	public String getActorSalaryRatio() {
		return this.actorSalaryRatio;
	}
	public void setActorSalaryRatio(String actorSalaryRatio) {
		this.actorSalaryRatio = actorSalaryRatio;
	}

	public String getMainActorSalaryRatio() {
		return this.mainActorSalaryRatio;
	}
	public void setMainActorSalaryRatio(String mainActorSalaryRatio) {
		this.mainActorSalaryRatio = mainActorSalaryRatio;
	}

	public String getPlayletProductionCost() {
		return this.playletProductionCost;
	}
	public void setPlayletProductionCost(String playletProductionCost) {
		this.playletProductionCost = playletProductionCost;
	}

}
