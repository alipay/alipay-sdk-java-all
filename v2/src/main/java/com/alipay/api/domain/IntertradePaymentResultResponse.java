package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 查询成功时返回的一条已结清原明细快照，包含明细金额、币种及关联发票。
 *
 * @author auto create
 * @since 1.0, 2026-12-10 20:18:03
 */
public class IntertradePaymentResultResponse extends AlipayObject {

	private static final long serialVersionUID = 5718637879267643911L;

	/**
	 * 该条原单明细全额结清的金额，单位为原币最小单位。
	 */
	@ApiField("amount_cent")
	private Long amountCent;

	/**
	 * 该条原单明细的商品编码。
	 */
	@ApiField("commodity_code")
	private String commodityCode;

	/**
	 * 结清金额对应的海图数字币种码，例如人民币为 156，美元为 840。
	 */
	@ApiField("currency")
	private String currency;

	/**
	 * 与本次查询一致的明细事件键，同一条通知的所有重试沿用此值。
	 */
	@ApiField("event_key")
	private String eventKey;

	/**
	 * 与本次查询一致的支付成功事件类型。
	 */
	@ApiField("event_type")
	private String eventType;

	/**
	 * 该条原单明细的实例 ID。
	 */
	@ApiField("instance_id")
	private String instanceId;

	/**
	 * 按量返回来源账单号，包年包月以原订单号核对。
	 */
	@ApiField("out_bill_no")
	private String outBillNo;

	/**
	 * 该条明细所属的原订单号。
	 */
	@ApiField("out_order_id")
	private String outOrderId;

	/**
	 * 该条原单明细已完全支付时返回 PAID。
	 */
	@ApiField("payment_status")
	private String paymentStatus;

	/**
	 * 该条原单明细对应的计财应收号，历史快照无法唯一对应时省略。
	 */
	@ApiField("receivable_no")
	private String receivableNo;

	/**
	 * 该条明细完成全额核销的业务时间，按 RFC 3339 返回 UTC。来源缺少该时间时省略。
	 */
	@ApiField("settled_at")
	private String settledAt;

	/**
	 * 国内站为 DOMESTIC，海外站为 OVERSEAS。
	 */
	@ApiField("site")
	private String site;

	/**
	 * 已封账按量为 DELAYED_SETTLE_BILL，包年包月为 PREPAY_BILL。
	 */
	@ApiField("source_type")
	private String sourceType;

	/**
	 * 多云平台客户标识，由国内 DO 或海外 OS 站点前缀拼接 PassportID 组成。按原字符串核对客户归属，保留前导零。
	 */
	@ApiField("source_uid")
	private String sourceUid;

	/**
	 * null
	 */
	@ApiListField("summaries")
	@ApiField("intertrade_payment_summary")
	private List<IntertradePaymentSummary> summaries;

	public Long getAmountCent() {
		return this.amountCent;
	}
	public void setAmountCent(Long amountCent) {
		this.amountCent = amountCent;
	}

	public String getCommodityCode() {
		return this.commodityCode;
	}
	public void setCommodityCode(String commodityCode) {
		this.commodityCode = commodityCode;
	}

	public String getCurrency() {
		return this.currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public String getEventKey() {
		return this.eventKey;
	}
	public void setEventKey(String eventKey) {
		this.eventKey = eventKey;
	}

	public String getEventType() {
		return this.eventType;
	}
	public void setEventType(String eventType) {
		this.eventType = eventType;
	}

	public String getInstanceId() {
		return this.instanceId;
	}
	public void setInstanceId(String instanceId) {
		this.instanceId = instanceId;
	}

	public String getOutBillNo() {
		return this.outBillNo;
	}
	public void setOutBillNo(String outBillNo) {
		this.outBillNo = outBillNo;
	}

	public String getOutOrderId() {
		return this.outOrderId;
	}
	public void setOutOrderId(String outOrderId) {
		this.outOrderId = outOrderId;
	}

	public String getPaymentStatus() {
		return this.paymentStatus;
	}
	public void setPaymentStatus(String paymentStatus) {
		this.paymentStatus = paymentStatus;
	}

	public String getReceivableNo() {
		return this.receivableNo;
	}
	public void setReceivableNo(String receivableNo) {
		this.receivableNo = receivableNo;
	}

	public String getSettledAt() {
		return this.settledAt;
	}
	public void setSettledAt(String settledAt) {
		this.settledAt = settledAt;
	}

	public String getSite() {
		return this.site;
	}
	public void setSite(String site) {
		this.site = site;
	}

	public String getSourceType() {
		return this.sourceType;
	}
	public void setSourceType(String sourceType) {
		this.sourceType = sourceType;
	}

	public String getSourceUid() {
		return this.sourceUid;
	}
	public void setSourceUid(String sourceUid) {
		this.sourceUid = sourceUid;
	}

	public List<IntertradePaymentSummary> getSummaries() {
		return this.summaries;
	}
	public void setSummaries(List<IntertradePaymentSummary> summaries) {
		this.summaries = summaries;
	}

}
