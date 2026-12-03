package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.retail.cashbackrelation.sync response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-24 16:53:01
 */
public class AlipayCommerceRetailCashbackrelationSyncResponse extends AlipayResponse {

	private static final long serialVersionUID = 2298376823933859551L;

	/** 
	 * 当前批次成功条数
	 */
	@ApiField("affected_count")
	private Long affectedCount;

	public void setAffectedCount(Long affectedCount) {
		this.affectedCount = affectedCount;
	}
	public Long getAffectedCount( ) {
		return this.affectedCount;
	}

}
