package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.domain.EpIncomeLevelInfo;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: zhima.credit.ep.incomelevel.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-02 16:38:00
 */
public class ZhimaCreditEpIncomelevelQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 3882328124662279747L;

	/** 
	 * 数据明细
	 */
	@ApiField("data")
	private EpIncomeLevelInfo data;

	/** 
	 * 查得标记：true，false
	 */
	@ApiField("data_found")
	private Boolean dataFound;

	public void setData(EpIncomeLevelInfo data) {
		this.data = data;
	}
	public EpIncomeLevelInfo getData( ) {
		return this.data;
	}

	public void setDataFound(Boolean dataFound) {
		this.dataFound = dataFound;
	}
	public Boolean getDataFound( ) {
		return this.dataFound;
	}

}
