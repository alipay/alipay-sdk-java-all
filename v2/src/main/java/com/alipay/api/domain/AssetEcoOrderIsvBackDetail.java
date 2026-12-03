package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 生态供应商订单动销明细
 *
 * @author auto create
 * @since 1.0, 2026-11-30 14:58:23
 */
public class AssetEcoOrderIsvBackDetail extends AlipayObject {

	private static final long serialVersionUID = 3717679142674574954L;

	/**
	 * 生态供应商编号
	 */
	@ApiField("eco_code")
	private String ecoCode;

	/**
	 * 动销状态：0 未动销（观察中，可翻转）/ 1 已动销 / 2 超期未动销（终态）
	 */
	@ApiField("effective_trade_status")
	private String effectiveTradeStatus;

	/**
	 * 是否有效订单：1 有效（已入选返佣候选）/ 0 未入选（可翻转）
	 */
	@ApiField("is_valid_order")
	private String isValidOrder;

	/**
	 * 外部交易平台订单号
	 */
	@ApiField("out_order_id")
	private String outOrderId;

	/**
	 * 数据版本日期（yyyyMMdd），标识该订单当前最新状态的同步执行日期
	 */
	@ApiField("update_date")
	private String updateDate;

	public String getEcoCode() {
		return this.ecoCode;
	}
	public void setEcoCode(String ecoCode) {
		this.ecoCode = ecoCode;
	}

	public String getEffectiveTradeStatus() {
		return this.effectiveTradeStatus;
	}
	public void setEffectiveTradeStatus(String effectiveTradeStatus) {
		this.effectiveTradeStatus = effectiveTradeStatus;
	}

	public String getIsValidOrder() {
		return this.isValidOrder;
	}
	public void setIsValidOrder(String isValidOrder) {
		this.isValidOrder = isValidOrder;
	}

	public String getOutOrderId() {
		return this.outOrderId;
	}
	public void setOutOrderId(String outOrderId) {
		this.outOrderId = outOrderId;
	}

	public String getUpdateDate() {
		return this.updateDate;
	}
	public void setUpdateDate(String updateDate) {
		this.updateDate = updateDate;
	}

}
