package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.domain.EpDebtLevelInfo;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: zhima.credit.ep.debtlevel.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-02 11:27:58
 */
public class ZhimaCreditEpDebtlevelQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 5764568377896835313L;

	/** 
	 * 数据明细
	 */
	@ApiField("data")
	private EpDebtLevelInfo data;

	/** 
	 * 查得标记：true，false
	 */
	@ApiField("data_found")
	private Boolean dataFound;

	public void setData(EpDebtLevelInfo data) {
		this.data = data;
	}
	public EpDebtLevelInfo getData( ) {
		return this.data;
	}

	public void setDataFound(Boolean dataFound) {
		this.dataFound = dataFound;
	}
	public Boolean getDataFound( ) {
		return this.dataFound;
	}

}
