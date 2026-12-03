package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: grandsecurity.bizrisks.cacertapply.verify.initialize response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-17 10:08:02
 */
public class GrandsecurityBizrisksCacertapplyVerifyInitializeResponse extends AlipayResponse {

	private static final long serialVersionUID = 7167246546347468616L;

	/** 
	 * 失败码
	 */
	@ApiField("error_code")
	private String errorCode;

	/** 
	 * 失败信息
	 */
	@ApiField("error_msg")
	private String errorMsg;

	/** 
	 * 扩展返回参数，无数据时返回 {}
	 */
	@ApiField("ext_params")
	private String extParams;

	/** 
	 * 成功是true，失败是false
	 */
	@ApiField("init_success")
	private Boolean initSuccess;

	/** 
	 * 核身唯一 ID；初始化成功时必返，失败时为 null
	 */
	@ApiField("verify_id")
	private String verifyId;

	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}
	public String getErrorCode( ) {
		return this.errorCode;
	}

	public void setErrorMsg(String errorMsg) {
		this.errorMsg = errorMsg;
	}
	public String getErrorMsg( ) {
		return this.errorMsg;
	}

	public void setExtParams(String extParams) {
		this.extParams = extParams;
	}
	public String getExtParams( ) {
		return this.extParams;
	}

	public void setInitSuccess(Boolean initSuccess) {
		this.initSuccess = initSuccess;
	}
	public Boolean getInitSuccess( ) {
		return this.initSuccess;
	}

	public void setVerifyId(String verifyId) {
		this.verifyId = verifyId;
	}
	public String getVerifyId( ) {
		return this.verifyId;
	}

}
