package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 加油站开票参数
 *
 * @author auto create
 * @since 1.0, 2026-12-01 14:23:25
 */
public class IndustryInvoiceRefinedOilGasStation extends AlipayObject {

	private static final long serialVersionUID = 3193338416938324776L;

	/**
	 * 加油卡发票号码列表
	 */
	@ApiListField("gas_card_invoice_no_list")
	@ApiField("string")
	private List<String> gasCardInvoiceNoList;

	/**
	 * 开票环节
	 */
	@ApiField("gas_card_invoice_stage")
	private String gasCardInvoiceStage;

	/**
	 * 加油站特定要素明细列表，当列表大于1，为汇总开票场景
	 */
	@ApiListField("gas_station_list")
	@ApiField("industry_invoice_gas_station_info")
	private List<IndustryInvoiceGasStationInfo> gasStationList;

	/**
	 * 汇总有效期截止日期，格式yyyy-MM-dd
	 */
	@ApiField("summary_end_date")
	private String summaryEndDate;

	/**
	 * 汇总有效期起始时间，格式yyyy-MM-dd
	 */
	@ApiField("summary_start_date")
	private String summaryStartDate;

	public List<String> getGasCardInvoiceNoList() {
		return this.gasCardInvoiceNoList;
	}
	public void setGasCardInvoiceNoList(List<String> gasCardInvoiceNoList) {
		this.gasCardInvoiceNoList = gasCardInvoiceNoList;
	}

	public String getGasCardInvoiceStage() {
		return this.gasCardInvoiceStage;
	}
	public void setGasCardInvoiceStage(String gasCardInvoiceStage) {
		this.gasCardInvoiceStage = gasCardInvoiceStage;
	}

	public List<IndustryInvoiceGasStationInfo> getGasStationList() {
		return this.gasStationList;
	}
	public void setGasStationList(List<IndustryInvoiceGasStationInfo> gasStationList) {
		this.gasStationList = gasStationList;
	}

	public String getSummaryEndDate() {
		return this.summaryEndDate;
	}
	public void setSummaryEndDate(String summaryEndDate) {
		this.summaryEndDate = summaryEndDate;
	}

	public String getSummaryStartDate() {
		return this.summaryStartDate;
	}
	public void setSummaryStartDate(String summaryStartDate) {
		this.summaryStartDate = summaryStartDate;
	}

}
