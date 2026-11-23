package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 订阅迁移
 *
 * @author auto create
 * @since 1.0, 2026-10-29 15:42:56
 */
public class AlipayTradeSubscriptionMigrateModel extends AlipayObject {

	private static final long serialVersionUID = 6657267628937891368L;

	/**
	 * 支付宝系统中用以唯一标识用户签约记录的编号
	 */
	@ApiField("agreement_no")
	private String agreementNo;

	/**
	 * 客户id，客户创建接口（alipay.trade.customer.create）返回的客户id
	 */
	@ApiField("customer_id")
	private String customerId;

	/**
	 * 待迁移的订阅当期结束时间，格式为yyyy-MM-dd HH:mm:ss。月维度下，当期结束后续费的下一期订阅到期时间，统一按照23:59:59进行默认处理。
	 */
	@ApiField("period_end")
	private String periodEnd;

	/**
	 * 当期实际扣款金额，单位分；用于迁移后在订阅侧进行升降机/退款时计算出对应的残值
	 */
	@ApiField("period_paid_amount")
	private Long periodPaidAmount;

	/**
	 * 待迁移的订阅当期开始时间，格式为yyyy-MM-dd HH:mm:ss
	 */
	@ApiField("period_start")
	private String periodStart;

	/**
	 * 当期扣款在支付宝的交易号，用于迁移后在订阅侧进行退款时能关联到原付款订单号
	 */
	@ApiField("period_trade_no")
	private String periodTradeNo;

	/**
	 * 价格创建接口（alipay.trade.price.create）返回的价格id，代表本次操作的目标价格信息
	 */
	@ApiField("price_id")
	private String priceId;

	/**
	 * 迁移目标商户appId，涉及主体变更时需传
	 */
	@ApiField("target_app_id")
	private String targetAppId;

	/**
	 * 迁移目标商户pid，涉及主体变更时需传
	 */
	@ApiField("target_pid")
	private String targetPid;

	public String getAgreementNo() {
		return this.agreementNo;
	}
	public void setAgreementNo(String agreementNo) {
		this.agreementNo = agreementNo;
	}

	public String getCustomerId() {
		return this.customerId;
	}
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	public String getPeriodEnd() {
		return this.periodEnd;
	}
	public void setPeriodEnd(String periodEnd) {
		this.periodEnd = periodEnd;
	}

	public Long getPeriodPaidAmount() {
		return this.periodPaidAmount;
	}
	public void setPeriodPaidAmount(Long periodPaidAmount) {
		this.periodPaidAmount = periodPaidAmount;
	}

	public String getPeriodStart() {
		return this.periodStart;
	}
	public void setPeriodStart(String periodStart) {
		this.periodStart = periodStart;
	}

	public String getPeriodTradeNo() {
		return this.periodTradeNo;
	}
	public void setPeriodTradeNo(String periodTradeNo) {
		this.periodTradeNo = periodTradeNo;
	}

	public String getPriceId() {
		return this.priceId;
	}
	public void setPriceId(String priceId) {
		this.priceId = priceId;
	}

	public String getTargetAppId() {
		return this.targetAppId;
	}
	public void setTargetAppId(String targetAppId) {
		this.targetAppId = targetAppId;
	}

	public String getTargetPid() {
		return this.targetPid;
	}
	public void setTargetPid(String targetPid) {
		this.targetPid = targetPid;
	}

}
