package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * AI付代买委托信息
 *
 * @author auto create
 * @since 1.0, 2026-11-17 20:13:00
 */
public class DelegationParams extends AlipayObject {

	private static final long serialVersionUID = 5681825279773625465L;

	/**
	 * 千问云机id
	 */
	@ApiField("acpid")
	private String acpid;

	/**
	 * 对AI付代买委托意图做描述
	 */
	@ApiField("delegation_desc")
	private String delegationDesc;

	/**
	 * 委托业务场景
	 */
	@ApiField("delegation_scene")
	private String delegationScene;

	/**
	 * 描述代买委托
	 */
	@ApiField("delegation_tag")
	private String delegationTag;

	/**
	 * 代理授权周期任务参数
	 */
	@ApiField("delegation_task_params")
	private DelegationTaskParams delegationTaskParams;

	/**
	 * 外部商户AI付代买委托id，用于委托申请成功后区分不同的委托任务
	 */
	@ApiField("external_delegation_id")
	private String externalDelegationId;

	/**
	 * 外部交易号列表
	 */
	@ApiField("external_tradeno_list")
	private String externalTradenoList;

	/**
	 * 首次扣款时间
	 */
	@ApiField("first_deduct_time")
	private String firstDeductTime;

	/**
	 * 商品图片链接
	 */
	@ApiField("goods_logo")
	private String goodsLogo;

	/**
	 * 商品名称
	 */
	@ApiField("goods_name")
	private String goodsName;

	/**
	 * 商品 SKU 信息
	 */
	@ApiField("goods_sku_info")
	private String goodsSkuInfo;

	/**
	 * AI付代买委托总限额，币种为人民币，单位为元
	 */
	@ApiField("max_total_amount")
	private String maxTotalAmount;

	/**
	 * 商户名称
	 */
	@ApiField("merchant_name")
	private String merchantName;

	/**
	 * 应用包名，用于查询对应应用名称
	 */
	@ApiField("package_name")
	private String packageName;

	/**
	 * A付委托代码运营信息
	 */
	@ApiField("pay_operation_info")
	private String payOperationInfo;

	/**
	 * 商品数量
	 */
	@ApiField("quantity")
	private Long quantity;

	/**
	 * AI委托授权单次限额，币种为人民币，金额为元
	 */
	@ApiField("quota_amount")
	private String quotaAmount;

	/**
	 * AI付代买委托总次数
	 */
	@ApiField("times_limit")
	private String timesLimit;

	/**
	 * AI付代买委托总次数 当前字段已废弃(拼写错误，迁移至times_limit字段)
	 */
	@ApiField("times_timit")
	@Deprecated
	private String timesTimit;

	/**
	 * AI付代买委托结束时间
	 */
	@ApiField("validity_end_time")
	private String validityEndTime;

	/**
	 * AI付代买委托任务起始时间
	 */
	@ApiField("validity_start_time")
	private String validityStartTime;

	public String getAcpid() {
		return this.acpid;
	}
	public void setAcpid(String acpid) {
		this.acpid = acpid;
	}

	public String getDelegationDesc() {
		return this.delegationDesc;
	}
	public void setDelegationDesc(String delegationDesc) {
		this.delegationDesc = delegationDesc;
	}

	public String getDelegationScene() {
		return this.delegationScene;
	}
	public void setDelegationScene(String delegationScene) {
		this.delegationScene = delegationScene;
	}

	public String getDelegationTag() {
		return this.delegationTag;
	}
	public void setDelegationTag(String delegationTag) {
		this.delegationTag = delegationTag;
	}

	public DelegationTaskParams getDelegationTaskParams() {
		return this.delegationTaskParams;
	}
	public void setDelegationTaskParams(DelegationTaskParams delegationTaskParams) {
		this.delegationTaskParams = delegationTaskParams;
	}

	public String getExternalDelegationId() {
		return this.externalDelegationId;
	}
	public void setExternalDelegationId(String externalDelegationId) {
		this.externalDelegationId = externalDelegationId;
	}

	public String getExternalTradenoList() {
		return this.externalTradenoList;
	}
	public void setExternalTradenoList(String externalTradenoList) {
		this.externalTradenoList = externalTradenoList;
	}

	public String getFirstDeductTime() {
		return this.firstDeductTime;
	}
	public void setFirstDeductTime(String firstDeductTime) {
		this.firstDeductTime = firstDeductTime;
	}

	public String getGoodsLogo() {
		return this.goodsLogo;
	}
	public void setGoodsLogo(String goodsLogo) {
		this.goodsLogo = goodsLogo;
	}

	public String getGoodsName() {
		return this.goodsName;
	}
	public void setGoodsName(String goodsName) {
		this.goodsName = goodsName;
	}

	public String getGoodsSkuInfo() {
		return this.goodsSkuInfo;
	}
	public void setGoodsSkuInfo(String goodsSkuInfo) {
		this.goodsSkuInfo = goodsSkuInfo;
	}

	public String getMaxTotalAmount() {
		return this.maxTotalAmount;
	}
	public void setMaxTotalAmount(String maxTotalAmount) {
		this.maxTotalAmount = maxTotalAmount;
	}

	public String getMerchantName() {
		return this.merchantName;
	}
	public void setMerchantName(String merchantName) {
		this.merchantName = merchantName;
	}

	public String getPackageName() {
		return this.packageName;
	}
	public void setPackageName(String packageName) {
		this.packageName = packageName;
	}

	public String getPayOperationInfo() {
		return this.payOperationInfo;
	}
	public void setPayOperationInfo(String payOperationInfo) {
		this.payOperationInfo = payOperationInfo;
	}

	public Long getQuantity() {
		return this.quantity;
	}
	public void setQuantity(Long quantity) {
		this.quantity = quantity;
	}

	public String getQuotaAmount() {
		return this.quotaAmount;
	}
	public void setQuotaAmount(String quotaAmount) {
		this.quotaAmount = quotaAmount;
	}

	public String getTimesLimit() {
		return this.timesLimit;
	}
	public void setTimesLimit(String timesLimit) {
		this.timesLimit = timesLimit;
	}

	public String getTimesTimit() {
		return this.timesTimit;
	}
	public void setTimesTimit(String timesTimit) {
		this.timesTimit = timesTimit;
	}

	public String getValidityEndTime() {
		return this.validityEndTime;
	}
	public void setValidityEndTime(String validityEndTime) {
		this.validityEndTime = validityEndTime;
	}

	public String getValidityStartTime() {
		return this.validityStartTime;
	}
	public void setValidityStartTime(String validityStartTime) {
		this.validityStartTime = validityStartTime;
	}

}
