package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.retail.cashbackrelation.sync response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-06 16:56:12
 */
public class AlipayCommerceRetailCashbackrelationSyncResponse extends AlipayResponse {

	private static final long serialVersionUID = 4458188395668237192L;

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
