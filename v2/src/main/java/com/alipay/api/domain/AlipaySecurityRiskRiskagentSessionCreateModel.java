package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 联防联控指挥中心对话创建
 *
 * @author auto create
 * @since 1.0, 2026-11-04 17:08:00
 */
public class AlipaySecurityRiskRiskagentSessionCreateModel extends AlipayObject {

	private static final long serialVersionUID = 5545989738177347373L;

	/**
	 * 动作详情,如研判分析、外呼预警、追金、处置
	 */
	@ApiField("action_context")
	private String actionContext;

	/**
	 * 动作类型;group_analysis=团伙研判(灵矍 用);analysis/waihu/zhuijin/punish 为 淘天 动作类型列表。不传灵矍 可能 Closed
	 */
	@ApiField("action_type")
	private String actionType;

	/**
	 * 联防联控码,固定 lflk
	 */
	@ApiField("business_code")
	private String businessCode;

	/**
	 * 业务场景,如 jituan / taotian
	 */
	@ApiField("business_scene")
	private String businessScene;

	/**
	 * 交互发生时间 YYYY-MM-DD HH:MM:SS,可选
	 */
	@ApiField("gmt_occur")
	private String gmtOccur;

	/**
	 * 主对象值;main_id_type=zfb_user_id_list 时多个 2088 uid 用逗号分隔
	 */
	@ApiField("main_id")
	private String mainId;

	/**
	 * 主对象类型;支付宝 id zfb_user_id / 多账户列表 zfb_user_id_list / 淘宝 id havanaid
	 */
	@ApiField("main_id_type")
	private String mainIdType;

	/**
	 * 咨询详情,如风险咨询、可信保障等
	 */
	@ApiField("query_context")
	private String queryContext;

	/**
	 * '查询ID'，用于标识一次查询请求的唯一编号
	 */
	@ApiField("query_id")
	private String queryId;

	/**
	 * 交互属性(agent 全量指令内容)JSON 串;action_type/risk_label/secondary 等已在顶层直读,本字段主要放额外扩展(如第三个账户信息交互)
	 */
	@ApiField("query_property")
	private String queryProperty;

	/**
	 * 咨询类型;灵矍 区分 risk / analysis / waihu / zhuijin
	 */
	@ApiField("query_type")
	private String queryType;

	/**
	 * 交互发起人 ID,默认秋濠工号 288xxxxxxxx
	 */
	@ApiField("query_user_id")
	private String queryUserId;

	/**
	 * 风险类型,可选
	 */
	@ApiField("risk_label")
	private String riskLabel;

	/**
	 * 次对象值,可选
	 */
	@ApiField("secondary_id")
	private String secondaryId;

	/**
	 * 次对象类型,可选
	 */
	@ApiField("secondary_id_type")
	private String secondaryIdType;

	/**
	 * 交易金额
单位是分,可选
	 */
	@ApiField("trade_amount")
	private String tradeAmount;

	/**
	 * 交易号,可选
	 */
	@ApiField("trade_no")
	private String tradeNo;

	public String getActionContext() {
		return this.actionContext;
	}
	public void setActionContext(String actionContext) {
		this.actionContext = actionContext;
	}

	public String getActionType() {
		return this.actionType;
	}
	public void setActionType(String actionType) {
		this.actionType = actionType;
	}

	public String getBusinessCode() {
		return this.businessCode;
	}
	public void setBusinessCode(String businessCode) {
		this.businessCode = businessCode;
	}

	public String getBusinessScene() {
		return this.businessScene;
	}
	public void setBusinessScene(String businessScene) {
		this.businessScene = businessScene;
	}

	public String getGmtOccur() {
		return this.gmtOccur;
	}
	public void setGmtOccur(String gmtOccur) {
		this.gmtOccur = gmtOccur;
	}

	public String getMainId() {
		return this.mainId;
	}
	public void setMainId(String mainId) {
		this.mainId = mainId;
	}

	public String getMainIdType() {
		return this.mainIdType;
	}
	public void setMainIdType(String mainIdType) {
		this.mainIdType = mainIdType;
	}

	public String getQueryContext() {
		return this.queryContext;
	}
	public void setQueryContext(String queryContext) {
		this.queryContext = queryContext;
	}

	public String getQueryId() {
		return this.queryId;
	}
	public void setQueryId(String queryId) {
		this.queryId = queryId;
	}

	public String getQueryProperty() {
		return this.queryProperty;
	}
	public void setQueryProperty(String queryProperty) {
		this.queryProperty = queryProperty;
	}

	public String getQueryType() {
		return this.queryType;
	}
	public void setQueryType(String queryType) {
		this.queryType = queryType;
	}

	public String getQueryUserId() {
		return this.queryUserId;
	}
	public void setQueryUserId(String queryUserId) {
		this.queryUserId = queryUserId;
	}

	public String getRiskLabel() {
		return this.riskLabel;
	}
	public void setRiskLabel(String riskLabel) {
		this.riskLabel = riskLabel;
	}

	public String getSecondaryId() {
		return this.secondaryId;
	}
	public void setSecondaryId(String secondaryId) {
		this.secondaryId = secondaryId;
	}

	public String getSecondaryIdType() {
		return this.secondaryIdType;
	}
	public void setSecondaryIdType(String secondaryIdType) {
		this.secondaryIdType = secondaryIdType;
	}

	public String getTradeAmount() {
		return this.tradeAmount;
	}
	public void setTradeAmount(String tradeAmount) {
		this.tradeAmount = tradeAmount;
	}

	public String getTradeNo() {
		return this.tradeNo;
	}
	public void setTradeNo(String tradeNo) {
		this.tradeNo = tradeNo;
	}

}
