package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.ins.pet.userprofileimage.check response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-18 17:41:58
 */
public class AlipayInsPetUserprofileimageCheckResponse extends AlipayResponse {

	private static final long serialVersionUID = 1235153525161919522L;

	/** 
	 * 照片校验结果码
	 */
	@ApiField("verify_code")
	private String verifyCode;

	/** 
	 * 照片校验结果说明
	 */
	@ApiField("verify_msg")
	private String verifyMsg;

	public void setVerifyCode(String verifyCode) {
		this.verifyCode = verifyCode;
	}
	public String getVerifyCode( ) {
		return this.verifyCode;
	}

	public void setVerifyMsg(String verifyMsg) {
		this.verifyMsg = verifyMsg;
	}
	public String getVerifyMsg( ) {
		return this.verifyMsg;
	}

}
