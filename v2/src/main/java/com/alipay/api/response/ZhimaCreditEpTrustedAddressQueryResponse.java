package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.domain.TrustedAddrInfo;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: zhima.credit.ep.trusted.address.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-02 14:07:58
 */
public class ZhimaCreditEpTrustedAddressQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 1284392514237721171L;

	/** 
	 * 数据明细，如果没有匹配记录，则返回空
	 */
	@ApiField("data")
	private TrustedAddrInfo data;

	/** 
	 * 查得标记：true / false
	 */
	@ApiField("data_found")
	private Boolean dataFound;

	public void setData(TrustedAddrInfo data) {
		this.data = data;
	}
	public TrustedAddrInfo getData( ) {
		return this.data;
	}

	public void setDataFound(Boolean dataFound) {
		this.dataFound = dataFound;
	}
	public Boolean getDataFound( ) {
		return this.dataFound;
	}

}
