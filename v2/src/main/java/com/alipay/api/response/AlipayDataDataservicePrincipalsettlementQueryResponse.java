package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.SettlementDailyDetail;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.data.dataservice.principalsettlement.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-10-30 10:55:44
 */
public class AlipayDataDataservicePrincipalsettlementQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 1678597998273847994L;

	/** 
	 * 广告主PID
	 */
	@ApiField("advertiser_pid")
	private String advertiserPid;

	/** 
	 * 委托人（子户）id
	 */
	@ApiField("principal_id")
	private String principalId;

	/** 
	 * 委托人（子户）PID
	 */
	@ApiField("principal_pid")
	private String principalPid;

	/** 
	 * 结算金额（元），高精度展示，最高返回7位小数，"type=MONTH"时返回
	 */
	@ApiField("settlement_amount")
	private String settlementAmount;

	/** 
	 * null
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

	public void setPrincipalId(String principalId) {
		this.principalId = principalId;
	}
	public String getPrincipalId( ) {
		return this.principalId;
	}

	public void setPrincipalPid(String principalPid) {
		this.principalPid = principalPid;
	}
	public String getPrincipalPid( ) {
		return this.principalPid;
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
