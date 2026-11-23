package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 分众返现活动投放计划同步
 *
 * @author auto create
 * @since 1.0, 2026-11-06 16:57:59
 */
public class AlipayCommerceRetailCashbackplanSyncModel extends AlipayObject {

	private static final long serialVersionUID = 6355167173568796377L;

	/**
	 * 基础信息，CREATE必填，修改基础信息时必填
	 */
	@ApiField("base_info")
	private String baseInfo;

	/**
	 * 分众侧投放计划ID，修改时必传
	 */
	@ApiField("delivery_plan_id")
	private String deliveryPlanId;

	/**
	 * 资金预算配置，部分商品类型CREATE必填，修改资金配置信息时必填
	 */
	@ApiField("fund_config")
	private String fundConfig;

	/**
	 * 操作类型，新增/修改
	 */
	@ApiField("operate_type")
	private String operateType;

	/**
	 * 触享侧业务唯一键ID，创建时必传
	 */
	@ApiField("out_biz_id")
	private String outBizId;

	public String getBaseInfo() {
		return this.baseInfo;
	}
	public void setBaseInfo(String baseInfo) {
		this.baseInfo = baseInfo;
	}

	public String getDeliveryPlanId() {
		return this.deliveryPlanId;
	}
	public void setDeliveryPlanId(String deliveryPlanId) {
		this.deliveryPlanId = deliveryPlanId;
	}

	public String getFundConfig() {
		return this.fundConfig;
	}
	public void setFundConfig(String fundConfig) {
		this.fundConfig = fundConfig;
	}

	public String getOperateType() {
		return this.operateType;
	}
	public void setOperateType(String operateType) {
		this.operateType = operateType;
	}

	public String getOutBizId() {
		return this.outBizId;
	}
	public void setOutBizId(String outBizId) {
		this.outBizId = outBizId;
	}

}
