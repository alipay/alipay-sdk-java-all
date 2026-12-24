package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-12-24 10:33:03
 */
public class RecycleFundFlowInfo extends AlipayObject {

	private static final long serialVersionUID = 5186168589735357892L;

	/**
	 * 金额，单位元，两位小数
	 */
	@ApiField("amount")
	private String amount;

	/**
	 * 资金业务子类
	 */
	@ApiField("fund_type")
	private String fundType;

	/**
	 * 操作/完成时间（yyyy-MM-dd HH:mm:ss）
	 */
	@ApiField("gmt_operate")
	private String gmtOperate;

	/**
	 * 资金状态
	 */
	@ApiField("status")
	private String status;

	/**
	 * 交易号
	 */
	@ApiField("trade_no")
	private String tradeNo;

	/**
	 * 资金类型，同出向资金消息枚举
	 */
	@ApiField("trade_type")
	private String tradeType;

	/**
	 * 券名
	 */
	@ApiField("voucher_name")
	private String voucherName;

	public String getAmount() {
		return this.amount;
	}
	public void setAmount(String amount) {
		this.amount = amount;
	}

	public String getFundType() {
		return this.fundType;
	}
	public void setFundType(String fundType) {
		this.fundType = fundType;
	}

	public String getGmtOperate() {
		return this.gmtOperate;
	}
	public void setGmtOperate(String gmtOperate) {
		this.gmtOperate = gmtOperate;
	}

	public String getStatus() {
		return this.status;
	}
	public void setStatus(String status) {
		this.status = status;
	}

	public String getTradeNo() {
		return this.tradeNo;
	}
	public void setTradeNo(String tradeNo) {
		this.tradeNo = tradeNo;
	}

	public String getTradeType() {
		return this.tradeType;
	}
	public void setTradeType(String tradeType) {
		this.tradeType = tradeType;
	}

	public String getVoucherName() {
		return this.voucherName;
	}
	public void setVoucherName(String voucherName) {
		this.voucherName = voucherName;
	}

}
