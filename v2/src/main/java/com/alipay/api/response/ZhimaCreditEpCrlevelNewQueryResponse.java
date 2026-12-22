package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.domain.DataProductCrRankInfo;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: zhima.credit.ep.crlevel.new.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-11 14:43:02
 */
public class ZhimaCreditEpCrlevelNewQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 4753457644996569997L;

	/** 
	 * 数据明细
	 */
	@ApiField("data")
	private DataProductCrRankInfo data;

	/** 
	 * 查得标记：true / false
	 */
	@ApiField("data_found")
	private Boolean dataFound;

	public void setData(DataProductCrRankInfo data) {
		this.data = data;
	}
	public DataProductCrRankInfo getData( ) {
		return this.data;
	}

	public void setDataFound(Boolean dataFound) {
		this.dataFound = dataFound;
	}
	public Boolean getDataFound( ) {
		return this.dataFound;
	}

}
