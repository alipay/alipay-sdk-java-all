package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.ebpp.ebpp.transfer.secondentry.create response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-30 11:43:07
 */
public class AlipayEbppEbppTransferSecondentryCreateResponse extends AlipayResponse {

	private static final long serialVersionUID = 5462878225397746675L;

	/** 
	 * 落库流水自增主键（ebpp_second_entry_record.id），success=true 时必返。使用方式：调用方须持久化并与 request_id 建立映射，用于对账、SYSTEM_ERROR 重试判断与排障。纯数字串。
	 */
	@ApiField("record_id")
	private String recordId;

	public void setRecordId(String recordId) {
		this.recordId = recordId;
	}
	public String getRecordId( ) {
		return this.recordId;
	}

}
