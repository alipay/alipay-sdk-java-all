package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-12-17 14:33:05
 */
public class TmallConvTransDetail extends AlipayObject {

	private static final long serialVersionUID = 6588292757473596411L;

	/**
	 * 广告点击日期，格式 yyyy-MM-dd
【示例值】2026-11-20
	 */
	@ApiField("clk_date")
	private String clkDate;

	/**
	 * 归因创意 ID
	 */
	@ApiField("conv_ad_id")
	private String convAdId;

	/**
	 * 归因创意名称
	 */
	@ApiField("conv_ad_name")
	private String convAdName;

	/**
	 * 归因单元ID
	 */
	@ApiField("conv_group_id")
	private String convGroupId;

	/**
	 * 归因单元名称
	 */
	@ApiField("conv_group_name")
	private String convGroupName;

	/**
	 * 归因计划 ID【示例值】251002493
	 */
	@ApiField("conv_plan_id")
	private String convPlanId;

	/**
	 * 归因计划名称
	 */
	@ApiField("conv_plan_name")
	private String convPlanName;

	/**
	 * 投放商品名称
	 */
	@ApiField("entity_name")
	private String entityName;

	/**
	 * 平台生成的商品 ID
	 */
	@ApiField("entity_no")
	private String entityNo;

	/**
	 * 商品外部 ID
	 */
	@ApiField("entity_out_item_id")
	private String entityOutItemId;

	/**
	 * 转化事件名称
	 */
	@ApiField("primary_conv_type")
	private String primaryConvType;

	/**
	 * 转化事件 code
	 */
	@ApiField("primary_conv_type_code")
	private String primaryConvTypeCode;

	/**
	 * 订单 ID。UDS 转化事件（147、148）的淘宝子订单号，非 UDS 转化事件 = -
	 */
	@ApiField("sub_order_no")
	private String subOrderNo;

	/**
	 * 交易金额（元）
	 */
	@ApiField("trade_amount")
	private String tradeAmount;

	/**
	 * 交易日期，格式 yyyy-MM-dd【示例值】2026-11-20
	 */
	@ApiField("trade_date")
	private String tradeDate;

	/**
	 * 交易号。非 UDS 转化事件 = 支付宝交易流水号，UDS 转化事件（147、148）= -
【示例值】2026111220001234
	 */
	@ApiField("trade_no")
	private String tradeNo;

	/**
	 * 支付时间，格式 yyyy-MM-dd HH:mm:ss
	 */
	@ApiField("trade_pay_time")
	private String tradePayTime;

	/**
	 * 收单 PID，无值时显示 -
	 */
	@ApiField("trade_pid")
	private String tradePid;

	public String getClkDate() {
		return this.clkDate;
	}
	public void setClkDate(String clkDate) {
		this.clkDate = clkDate;
	}

	public String getConvAdId() {
		return this.convAdId;
	}
	public void setConvAdId(String convAdId) {
		this.convAdId = convAdId;
	}

	public String getConvAdName() {
		return this.convAdName;
	}
	public void setConvAdName(String convAdName) {
		this.convAdName = convAdName;
	}

	public String getConvGroupId() {
		return this.convGroupId;
	}
	public void setConvGroupId(String convGroupId) {
		this.convGroupId = convGroupId;
	}

	public String getConvGroupName() {
		return this.convGroupName;
	}
	public void setConvGroupName(String convGroupName) {
		this.convGroupName = convGroupName;
	}

	public String getConvPlanId() {
		return this.convPlanId;
	}
	public void setConvPlanId(String convPlanId) {
		this.convPlanId = convPlanId;
	}

	public String getConvPlanName() {
		return this.convPlanName;
	}
	public void setConvPlanName(String convPlanName) {
		this.convPlanName = convPlanName;
	}

	public String getEntityName() {
		return this.entityName;
	}
	public void setEntityName(String entityName) {
		this.entityName = entityName;
	}

	public String getEntityNo() {
		return this.entityNo;
	}
	public void setEntityNo(String entityNo) {
		this.entityNo = entityNo;
	}

	public String getEntityOutItemId() {
		return this.entityOutItemId;
	}
	public void setEntityOutItemId(String entityOutItemId) {
		this.entityOutItemId = entityOutItemId;
	}

	public String getPrimaryConvType() {
		return this.primaryConvType;
	}
	public void setPrimaryConvType(String primaryConvType) {
		this.primaryConvType = primaryConvType;
	}

	public String getPrimaryConvTypeCode() {
		return this.primaryConvTypeCode;
	}
	public void setPrimaryConvTypeCode(String primaryConvTypeCode) {
		this.primaryConvTypeCode = primaryConvTypeCode;
	}

	public String getSubOrderNo() {
		return this.subOrderNo;
	}
	public void setSubOrderNo(String subOrderNo) {
		this.subOrderNo = subOrderNo;
	}

	public String getTradeAmount() {
		return this.tradeAmount;
	}
	public void setTradeAmount(String tradeAmount) {
		this.tradeAmount = tradeAmount;
	}

	public String getTradeDate() {
		return this.tradeDate;
	}
	public void setTradeDate(String tradeDate) {
		this.tradeDate = tradeDate;
	}

	public String getTradeNo() {
		return this.tradeNo;
	}
	public void setTradeNo(String tradeNo) {
		this.tradeNo = tradeNo;
	}

	public String getTradePayTime() {
		return this.tradePayTime;
	}
	public void setTradePayTime(String tradePayTime) {
		this.tradePayTime = tradePayTime;
	}

	public String getTradePid() {
		return this.tradePid;
	}
	public void setTradePid(String tradePid) {
		this.tradePid = tradePid;
	}

}
