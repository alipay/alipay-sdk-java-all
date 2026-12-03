package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.SettlementDailyDetail;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.data.dataservice.settlement.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-10-30 10:58:03
 */
public class AlipayDataDataserviceSettlementQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 7334593298191648436L;

	/** 
	 * 广告主PID
	 */
	@ApiField("advertiser_pid")
	private String advertiserPid;

	/** 
	 * 结算金额（元），高精度展示，最高返回7位小数，"type=MONTH"时返回
	 */
	@ApiField("settlement_amount")
	private String settlementAmount;

	/** 
	 * 结算日期列表，"type=DAY"时返回
	 */
	@ApiListField("settlement_date_list")
	@ApiField("settlement_daily_detail")
	private List<SettlementDailyDetail> settlementDateList;

	/** 
	 * 结算月份，格式：YYYY-MM
	 */
	@ApiField("settlement_month")
	private String settlementMonth;

	/** 
	 * 查询类型：DAY-天粒度，MONTH-月粒度
	 */
	@ApiField("type")
	private String type;

	public void setAdvertiserPid(String advertiserPid) {
		this.advertiserPid = advertiserPid;
	}
	public String getAdvertiserPid( ) {
		return this.advertiserPid;
	}

	public void setSettlementAmount(String settlementAmount) {
		this.settlementAmount = settlementAmount;
	}
	public String getSettlementAmount( ) {
		return this.settlementAmount;
	}

	public void setSettlementDateList(List<SettlementDailyDetail> settlementDateList) {
		this.settlementDateList = settlementDateList;
	}
	public List<SettlementDailyDetail> getSettlementDateList( ) {
		return this.settlementDateList;
	}

	public void setSettlementMonth(String settlementMonth) {
		this.settlementMonth = settlementMonth;
	}
	public String getSettlementMonth( ) {
		return this.settlementMonth;
	}

	public void setType(String type) {
		this.type = type;
	}
	public String getType( ) {
		return this.type;
	}

}
