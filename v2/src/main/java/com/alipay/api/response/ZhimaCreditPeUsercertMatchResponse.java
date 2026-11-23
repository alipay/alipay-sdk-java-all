package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: zhima.credit.pe.usercert.match response.
 * 
 * @author auto create
 * @since 1.0, 2026-10-29 21:08:00
 */
public class ZhimaCreditPeUsercertMatchResponse extends AlipayResponse {

	private static final long serialVersionUID = 1873899218139142428L;

	/** 
	 * 仅命中时设置，值为身份证后六位，绝不返回完整证件号。
	 */
	@ApiField("cert_no")
	private String certNo;

	/** 
	 * 是否命中商户提供的证件后六位。
	 */
	@ApiField("matched")
	private Boolean matched;

	public void setCertNo(String certNo) {
		this.certNo = certNo;
	}
	public String getCertNo( ) {
		return this.certNo;
	}

	public void setMatched(Boolean matched) {
		this.matched = matched;
	}
	public Boolean getMatched( ) {
		return this.matched;
	}

}
