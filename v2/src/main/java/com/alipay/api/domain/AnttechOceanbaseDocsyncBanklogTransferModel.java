package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 资金流水充值
 *
 * @author auto create
 * @since 1.0, 2026-11-03 21:27:58
 */
public class AnttechOceanbaseDocsyncBanklogTransferModel extends AlipayObject {

	private static final long serialVersionUID = 4555647536899561738L;

	/**
	 * 客资流水银行账号，来源为客资时必填
	 */
	@ApiField("account_no")
	private String accountNo;

	/**
	 * 银行流水明细
	 */
	@ApiField("bank_log_dto")
	private BankLogDTO bankLogDto;

	/**
	 * 业务身份
	 */
	@ApiField("business_code")
	private String businessCode;

	/**
	 * 充值金额，单位元，小数点2位
	 */
	@ApiField("charge_amount")
	private String chargeAmount;

	/**
	 * 充值币种，如156(CNY)、840(USD)
	 */
	@ApiField("charge_ccy")
	private String chargeCcy;

	/**
	 * 跨币种标识
	 */
	@ApiField("crossccy_flag")
	private Boolean crossccyFlag;

	/**
	 * 充值汇率（单位：CNY/USD，即1美元兑人民币汇率）
	 */
	@ApiField("exchange")
	private String exchange;

	/**
	 * 流水来源，财资或客资
	 */
	@ApiField("fundlog_source")
	private String fundlogSource;

	/**
	 * 银行流水log_id
	 */
	@ApiField("id")
	private String id;

	/**
	 * 收入类型
	 */
	@ApiField("income_type")
	private String incomeType;

	/**
	 * 机构ID
	 */
	@ApiField("inst_id")
	private String instId;

	/**
	 * 目标pid
	 */
	@ApiField("ip_role_id")
	private String ipRoleId;

	/**
	 * 客资流水关联键，来源为客资时必填
	 */
	@ApiField("link_no")
	private String linkNo;

	/**
	 * 备注
	 */
	@ApiField("memo")
	private String memo;

	/**
	 * 操作人
	 */
	@ApiField("operator")
	private String operator;

	/**
	 * 关联方库中标准往来段编码
	 */
	@ApiField("trading_partner_code")
	private String tradingPartnerCode;

	/**
	 * 关联方类型
	 */
	@ApiField("trading_partner_type")
	private String tradingPartnerType;

	/**
	 * 交易日期，格式为yyyy-MM-dd HH:mm:ss
	 */
	@ApiField("trans_dt")
	private String transDt;

	public String getAccountNo() {
		return this.accountNo;
	}
	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}

	public BankLogDTO getBankLogDto() {
		return this.bankLogDto;
	}
	public void setBankLogDto(BankLogDTO bankLogDto) {
		this.bankLogDto = bankLogDto;
	}

	public String getBusinessCode() {
		return this.businessCode;
	}
	public void setBusinessCode(String businessCode) {
		this.businessCode = businessCode;
	}

	public String getChargeAmount() {
		return this.chargeAmount;
	}
	public void setChargeAmount(String chargeAmount) {
		this.chargeAmount = chargeAmount;
	}

	public String getChargeCcy() {
		return this.chargeCcy;
	}
	public void setChargeCcy(String chargeCcy) {
		this.chargeCcy = chargeCcy;
	}

	public Boolean getCrossccyFlag() {
		return this.crossccyFlag;
	}
	public void setCrossccyFlag(Boolean crossccyFlag) {
		this.crossccyFlag = crossccyFlag;
	}

	public String getExchange() {
		return this.exchange;
	}
	public void setExchange(String exchange) {
		this.exchange = exchange;
	}

	public String getFundlogSource() {
		return this.fundlogSource;
	}
	public void setFundlogSource(String fundlogSource) {
		this.fundlogSource = fundlogSource;
	}

	public String getId() {
		return this.id;
	}
	public void setId(String id) {
		this.id = id;
	}

	public String getIncomeType() {
		return this.incomeType;
	}
	public void setIncomeType(String incomeType) {
		this.incomeType = incomeType;
	}

	public String getInstId() {
		return this.instId;
	}
	public void setInstId(String instId) {
		this.instId = instId;
	}

	public String getIpRoleId() {
		return this.ipRoleId;
	}
	public void setIpRoleId(String ipRoleId) {
		this.ipRoleId = ipRoleId;
	}

	public String getLinkNo() {
		return this.linkNo;
	}
	public void setLinkNo(String linkNo) {
		this.linkNo = linkNo;
	}

	public String getMemo() {
		return this.memo;
	}
	public void setMemo(String memo) {
		this.memo = memo;
	}

	public String getOperator() {
		return this.operator;
	}
	public void setOperator(String operator) {
		this.operator = operator;
	}

	public String getTradingPartnerCode() {
		return this.tradingPartnerCode;
	}
	public void setTradingPartnerCode(String tradingPartnerCode) {
		this.tradingPartnerCode = tradingPartnerCode;
	}

	public String getTradingPartnerType() {
		return this.tradingPartnerType;
	}
	public void setTradingPartnerType(String tradingPartnerType) {
		this.tradingPartnerType = tradingPartnerType;
	}

	public String getTransDt() {
		return this.transDt;
	}
	public void setTransDt(String transDt) {
		this.transDt = transDt;
	}

}
