package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-11-05 10:53:01
 */
public class QuotationKLineDTO extends AlipayObject {

	private static final long serialVersionUID = 6317539352818278952L;

	/**
	 * 成交额：根据证券所属市场，A股单位为人民币元，港股单位为港币元；无数据时为空
	 */
	@ApiField("amount")
	private String amount;

	/**
	 * 收盘价：根据证券所属市场，A股单位为人民币元，港股单位为港币元
	 */
	@ApiField("close")
	private String close;

	/**
	 * K线时间，Unix 毫秒时间戳；日K和分钟K均保留原始时间。
	 */
	@ApiField("date")
	private Long date;

	/**
	 * 最高价：根据证券所属市场，A股单位为人民币元，港股单位为港币元
	 */
	@ApiField("high")
	private String high;

	/**
	 * 最低价：根据证券所属市场，A股单位为人民币元，港股单位为港币元
	 */
	@ApiField("low")
	private String low;

	/**
	 * 开盘价：根据证券所属市场，A股单位为人民币元，港股单位为港币元
	 */
	@ApiField("open")
	private String open;

	/**
	 * 前一交易日收盘价：根据证券所属市场，A股单位为人民币元，港股单位为港币元；无数据时为空
	 */
	@ApiField("previous_close")
	private String previousClose;

	/**
	 * 证券唯一编码，格式为证券代码.市场，例如600519.SH
	 */
	@ApiField("symbol")
	private String symbol;

	/**
	 * 成交量：单位为股；无数据时为空
	 */
	@ApiField("volume")
	private String volume;

	public String getAmount() {
		return this.amount;
	}
	public void setAmount(String amount) {
		this.amount = amount;
	}

	public String getClose() {
		return this.close;
	}
	public void setClose(String close) {
		this.close = close;
	}

	public Long getDate() {
		return this.date;
	}
	public void setDate(Long date) {
		this.date = date;
	}

	public String getHigh() {
		return this.high;
	}
	public void setHigh(String high) {
		this.high = high;
	}

	public String getLow() {
		return this.low;
	}
	public void setLow(String low) {
		this.low = low;
	}

	public String getOpen() {
		return this.open;
	}
	public void setOpen(String open) {
		this.open = open;
	}

	public String getPreviousClose() {
		return this.previousClose;
	}
	public void setPreviousClose(String previousClose) {
		this.previousClose = previousClose;
	}

	public String getSymbol() {
		return this.symbol;
	}
	public void setSymbol(String symbol) {
		this.symbol = symbol;
	}

	public String getVolume() {
		return this.volume;
	}
	public void setVolume(String volume) {
		this.volume = volume;
	}

}
