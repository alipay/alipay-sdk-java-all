package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.fund.wallet.transfer.create response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-01 00:07:45
 */
public class AlipayFundWalletTransferCreateResponse extends AlipayResponse {

	private static final long serialVersionUID = 7837939116345373519L;

	/** 
	 * 互转单据id
	 */
	@ApiField("bill_no")
	private String billNo;

	public void setBillNo(String billNo) {
		this.billNo = billNo;
	}
	public String getBillNo( ) {
		return this.billNo;
	}

}
