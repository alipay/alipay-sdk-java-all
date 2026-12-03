package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-11-30 19:57:58
 */
public class SymbolAttachDTO extends AlipayObject {

	private static final long serialVersionUID = 2143645237162261321L;

	/**
	 * ETF全称名称
	 */
	@ApiField("ex_name")
	private String exName;

	/**
	 * 上市日期
	 */
	@ApiField("issue_start_date")
	private Long issueStartDate;

	/**
	 * 上市状态
	 */
	@ApiField("listed_status")
	private String listedStatus;

	/**
	 * 最小认购价格，单位为元
	 */
	@ApiField("min_applying_price")
	private String minApplyingPrice;

	/**
	 * 本地名称
	 */
	@ApiField("name")
	private String name;

	/**
	 * 标的符号
	 */
	@ApiField("symbol")
	private String symbol;

	/**
	 * 标的代码
	 */
	@ApiField("symbol_code")
	private String symbolCode;

	/**
	 * 业务分类
	 */
	@ApiField("type")
	private String type;

	/**
	 * 认购价格，单位为元
	 */
	@ApiField("unit_issue_price")
	private String unitIssuePrice;

	public String getExName() {
		return this.exName;
	}
	public void setExName(String exName) {
		this.exName = exName;
	}

	public Long getIssueStartDate() {
		return this.issueStartDate;
	}
	public void setIssueStartDate(Long issueStartDate) {
		this.issueStartDate = issueStartDate;
	}

	public String getListedStatus() {
		return this.listedStatus;
	}
	public void setListedStatus(String listedStatus) {
		this.listedStatus = listedStatus;
	}

	public String getMinApplyingPrice() {
		return this.minApplyingPrice;
	}
	public void setMinApplyingPrice(String minApplyingPrice) {
		this.minApplyingPrice = minApplyingPrice;
	}

	public String getName() {
		return this.name;
	}
	public void setName(String name) {
		this.name = name;
	}

	public String getSymbol() {
		return this.symbol;
	}
	public void setSymbol(String symbol) {
		this.symbol = symbol;
	}

	public String getSymbolCode() {
		return this.symbolCode;
	}
	public void setSymbolCode(String symbolCode) {
		this.symbolCode = symbolCode;
	}

	public String getType() {
		return this.type;
	}
	public void setType(String type) {
		this.type = type;
	}

	public String getUnitIssuePrice() {
		return this.unitIssuePrice;
	}
	public void setUnitIssuePrice(String unitIssuePrice) {
		this.unitIssuePrice = unitIssuePrice;
	}

}
