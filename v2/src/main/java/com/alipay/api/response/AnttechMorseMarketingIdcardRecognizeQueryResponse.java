package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: anttech.morse.marketing.idcard.recognize.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-06 10:33:00
 */
public class AnttechMorseMarketingIdcardRecognizeQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 6142893455926868753L;

	/** 
	 * true	本次查询业务流水号（成功 / 失败均返回）
	 */
	@ApiField("biz_no")
	private String bizNo;

	/** 
	 * 质检结果，与质检接口落库结果同值
	 */
	@ApiField("check_result")
	private String checkResult;

	/** 
	 * 证件裁剪状态（预留能力），本期固定返回 NOT_TRIGGERED
	 */
	@ApiField("crop_status")
	private String cropStatus;

	/** 
	 * OCR 识别结果密文，仅 ocr_status=SUCCESS 时返回
	 */
	@ApiField("ocr_result")
	private String ocrResult;

	/** 
	 * OCR 识别状态
	 */
	@ApiField("ocr_status")
	private String ocrStatus;

	/** 
	 * 质检是否放行：true=质检通过 / 降级放行
	 */
	@ApiField("passed")
	private Boolean passed;

	/** 
	 * 回显质检请求 request_id
	 */
	@ApiField("request_id")
	private String requestId;

	/** 
	 * 证件面：portrait=人像面 / emblem=国徽面
	 */
	@ApiField("side")
	private String side;

	public void setBizNo(String bizNo) {
		this.bizNo = bizNo;
	}
	public String getBizNo( ) {
		return this.bizNo;
	}

	public void setCheckResult(String checkResult) {
		this.checkResult = checkResult;
	}
	public String getCheckResult( ) {
		return this.checkResult;
	}

	public void setCropStatus(String cropStatus) {
		this.cropStatus = cropStatus;
	}
	public String getCropStatus( ) {
		return this.cropStatus;
	}

	public void setOcrResult(String ocrResult) {
		this.ocrResult = ocrResult;
	}
	public String getOcrResult( ) {
		return this.ocrResult;
	}

	public void setOcrStatus(String ocrStatus) {
		this.ocrStatus = ocrStatus;
	}
	public String getOcrStatus( ) {
		return this.ocrStatus;
	}

	public void setPassed(Boolean passed) {
		this.passed = passed;
	}
	public Boolean getPassed( ) {
		return this.passed;
	}

	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}
	public String getRequestId( ) {
		return this.requestId;
	}

	public void setSide(String side) {
		this.side = side;
	}
	public String getSide( ) {
		return this.side;
	}

}
