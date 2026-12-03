package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 股票历史K线行情查询
 *
 * @author auto create
 * @since 1.0, 2026-11-05 10:53:01
 */
public class AlipayFinanceQuotationQuotetradeopenKlineBatchqueryModel extends AlipayObject {

	private static final long serialVersionUID = 2248843379215328743L;

	/**
	 * 查询结束时间，Unix 毫秒时间戳；可精确指定分钟 K 线的时间范围
	 */
	@ApiField("end")
	private Long end;

	/**
	 * K线周期，对应行情协议枚举名称；不传默认P_Day1
	 */
	@ApiField("period")
	private String period;

	/**
	 * 复权方式，对应行情协议枚举名称；不传默认SplitNone
	 */
	@ApiField("split")
	private String split;

	/**
	 * 查询开始时间，Unix 毫秒时间戳；可精确指定分钟 K 线的时间范围
	 */
	@ApiField("start")
	private Long start;

	/**
	 * null
	 */
	@ApiListField("symbols")
	@ApiField("string")
	private List<String> symbols;

	public Long getEnd() {
		return this.end;
	}
	public void setEnd(Long end) {
		this.end = end;
	}

	public String getPeriod() {
		return this.period;
	}
	public void setPeriod(String period) {
		this.period = period;
	}

	public String getSplit() {
		return this.split;
	}
	public void setSplit(String split) {
		this.split = split;
	}

	public Long getStart() {
		return this.start;
	}
	public void setStart(Long start) {
		this.start = start;
	}

	public List<String> getSymbols() {
		return this.symbols;
	}
	public void setSymbols(List<String> symbols) {
		this.symbols = symbols;
	}

}
