package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.domain.EpRiskLevelInfo;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: zhima.credit.ep.risklevel.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-02 10:58:03
 */
public class ZhimaCreditEpRisklevelQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 4535826369428227667L;

	/** 
	 * 数据明细
	 */
	@ApiField("data")
	private EpRiskLevelInfo data;

	/** 
	 * 查得标记：true，false
	 */
	@ApiField("data_found")
	private Boolean dataFound;

	public void setData(EpRiskLevelInfo data) {
		this.data = data;
	}
	public EpRiskLevelInfo getData( ) {
		return this.data;
	}

	public void setDataFound(Boolean dataFound) {
		this.dataFound = dataFound;
	}
	public Boolean getDataFound( ) {
		return this.dataFound;
	}

}
