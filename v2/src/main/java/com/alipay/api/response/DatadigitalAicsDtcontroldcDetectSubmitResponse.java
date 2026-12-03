package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: datadigital.aics.dtcontroldc.detect.submit response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-20 10:48:58
 */
public class DatadigitalAicsDtcontroldcDetectSubmitResponse extends AlipayResponse {

	private static final long serialVersionUID = 2418816347788889165L;

	/** 
	 * 结果数据
	 */
	@ApiField("data")
	private String data;

	/** 
	 * 业务说明
	 */
	@ApiField("message")
	private String message;

	/** 
	 * 质检结果id
	 */
	@ApiField("qc_detect_result_id")
	private String qcDetectResultId;

	/** 
	 * 业务编码
	 */
	@ApiField("result_code")
	private String resultCode;

	public void setData(String data) {
		this.data = data;
	}
	public String getData( ) {
		return this.data;
	}

	public void setMessage(String message) {
		this.message = message;
	}
	public String getMessage( ) {
		return this.message;
	}

	public void setQcDetectResultId(String qcDetectResultId) {
		this.qcDetectResultId = qcDetectResultId;
	}
	public String getQcDetectResultId( ) {
		return this.qcDetectResultId;
	}

	public void setResultCode(String resultCode) {
		this.resultCode = resultCode;
	}
	public String getResultCode( ) {
		return this.resultCode;
	}

}
