package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.medical.hdfdicom.migrate.sync response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-24 18:01:06
 */
public class AlipayCommerceMedicalHdfdicomMigrateSyncResponse extends AlipayResponse {

	private static final long serialVersionUID = 7462154933562675492L;

	/** 
	 * 附件
	 */
	@ApiField("afts_id")
	private String aftsId;

	public void setAftsId(String aftsId) {
		this.aftsId = aftsId;
	}
	public String getAftsId( ) {
		return this.aftsId;
	}

}
