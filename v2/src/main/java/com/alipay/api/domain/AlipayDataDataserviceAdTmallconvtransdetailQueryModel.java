package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 天猫链路转化归因交易明细查询
 *
 * @author auto create
 * @since 1.0, 2026-12-17 14:33:05
 */
public class AlipayDataDataserviceAdTmallconvtransdetailQueryModel extends AlipayObject {

	private static final long serialVersionUID = 3536364999564689887L;

	/**
	 * 归因效期。默认 1 天。
【枚举值】1（1天）、3（3天）、7（7天）、15（15天）
	 */
	@ApiField("conv_attribution_time")
	private String convAttributionTime;

	/**
	 * null
	 */
	@ApiListField("conv_event_code_list")
	@ApiField("string")
	private List<String> convEventCodeList;

	/**
	 * 默认值：CONVERSION_TIME
【枚举值】
转化时间归因: CONVERSION_TIME
计费时间归因: CHARGE_TIME
	 */
	@ApiField("conversion_time_join_rule")
	private String conversionTimeJoinRule;

	/**
	 * null
	 */
	@ApiListField("creative_id_list")
	@ApiField("string")
	private List<String> creativeIdList;

	/**
	 * 页码，分页查询的页码从 1 开始。
	 */
	@ApiField("current")
	private Long current;

	/**
	 * 过滤维度由 conversion_time_join_rule 决定：CONVERSION_TIME（默认）时按交易日期过滤，CHARGE_TIME 时按广告点击日期过滤。
查询的日期跨度<=92 天
	 */
	@ApiField("end_date")
	private String endDate;

	/**
	 * 本接口仅支持 PHYSICAL（实物商品），天猫链路转化归因交易明细仅在实物商品分析报表下存在。
	 */
	@ApiField("entity_data_type")
	private String entityDataType;

	/**
	 * null
	 */
	@ApiListField("entity_library_id_list")
	@ApiField("string")
	private List<String> entityLibraryIdList;

	/**
	 * null
	 */
	@ApiListField("entity_no_list")
	@ApiField("string")
	private List<String> entityNoList;

	/**
	 * null
	 */
	@ApiListField("group_id_list")
	@ApiField("string")
	private List<String> groupIdList;

	/**
	 * 【枚举值（会新增）】
tag901800 — 电商店铺商品推广（UDS版）
tag901310 — 外部商品库推广
tag901600 — 目标人群进店
tag901400 — 小程序商品推广
tag901200 — 电商店铺商品推广
tag901900 — 商品快测
	 */
	@ApiField("marketing_target")
	private String marketingTarget;

	/**
	 * 单页最大数据条数。
默认：10
	 */
	@ApiField("page_size")
	private Long pageSize;

	/**
	 * null
	 */
	@ApiListField("plan_id_list")
	@ApiField("string")
	private List<String> planIdList;

	/**
	 * 商家标识，在广告投放平台获取
	 */
	@ApiField("principal_tag")
	private String principalTag;

	/**
	 * 过滤维度由 conversion_time_join_rule 决定：CONVERSION_TIME（默认）时按交易日期过滤，CHARGE_TIME 时按广告点击日期过滤。
查询的日期跨度<=92 天
	 */
	@ApiField("start_date")
	private String startDate;

	/**
	 * 交易号精确筛选。仅对非 UDS 转化事件（262/833/789）生效，UDS 事件无交易流水号。
	 */
	@ApiField("trade_no")
	private String tradeNo;

	/**
	 * 收单 PID 精确筛选
	 */
	@ApiField("trade_pid")
	private String tradePid;

	public String getConvAttributionTime() {
		return this.convAttributionTime;
	}
	public void setConvAttributionTime(String convAttributionTime) {
		this.convAttributionTime = convAttributionTime;
	}

	public List<String> getConvEventCodeList() {
		return this.convEventCodeList;
	}
	public void setConvEventCodeList(List<String> convEventCodeList) {
		this.convEventCodeList = convEventCodeList;
	}

	public String getConversionTimeJoinRule() {
		return this.conversionTimeJoinRule;
	}
	public void setConversionTimeJoinRule(String conversionTimeJoinRule) {
		this.conversionTimeJoinRule = conversionTimeJoinRule;
	}

	public List<String> getCreativeIdList() {
		return this.creativeIdList;
	}
	public void setCreativeIdList(List<String> creativeIdList) {
		this.creativeIdList = creativeIdList;
	}

	public Long getCurrent() {
		return this.current;
	}
	public void setCurrent(Long current) {
		this.current = current;
	}

	public String getEndDate() {
		return this.endDate;
	}
	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

	public String getEntityDataType() {
		return this.entityDataType;
	}
	public void setEntityDataType(String entityDataType) {
		this.entityDataType = entityDataType;
	}

	public List<String> getEntityLibraryIdList() {
		return this.entityLibraryIdList;
	}
	public void setEntityLibraryIdList(List<String> entityLibraryIdList) {
		this.entityLibraryIdList = entityLibraryIdList;
	}

	public List<String> getEntityNoList() {
		return this.entityNoList;
	}
	public void setEntityNoList(List<String> entityNoList) {
		this.entityNoList = entityNoList;
	}

	public List<String> getGroupIdList() {
		return this.groupIdList;
	}
	public void setGroupIdList(List<String> groupIdList) {
		this.groupIdList = groupIdList;
	}

	public String getMarketingTarget() {
		return this.marketingTarget;
	}
	public void setMarketingTarget(String marketingTarget) {
		this.marketingTarget = marketingTarget;
	}

	public Long getPageSize() {
		return this.pageSize;
	}
	public void setPageSize(Long pageSize) {
		this.pageSize = pageSize;
	}

	public List<String> getPlanIdList() {
		return this.planIdList;
	}
	public void setPlanIdList(List<String> planIdList) {
		this.planIdList = planIdList;
	}

	public String getPrincipalTag() {
		return this.principalTag;
	}
	public void setPrincipalTag(String principalTag) {
		this.principalTag = principalTag;
	}

	public String getStartDate() {
		return this.startDate;
	}
	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}

	public String getTradeNo() {
		return this.tradeNo;
	}
	public void setTradeNo(String tradeNo) {
		this.tradeNo = tradeNo;
	}

	public String getTradePid() {
		return this.tradePid;
	}
	public void setTradePid(String tradePid) {
		this.tradePid = tradePid;
	}

}
