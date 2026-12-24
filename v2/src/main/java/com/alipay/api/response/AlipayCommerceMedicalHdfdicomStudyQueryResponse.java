package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.medical.hdfdicom.study.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-24 18:03:02
 */
public class AlipayCommerceMedicalHdfdicomStudyQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 2236316914663122991L;

	/** 
	 * 影像Id
	 */
	@ApiField("dicom_id")
	private Long dicomId;

	/** 
	 * 错误数
	 */
	@ApiField("parse_error_count")
	private Long parseErrorCount;

	/** 
	 * 解析结果
	 */
	@ApiField("parse_result")
	private String parseResult;

	/** 
	 * 检查/事件Id
	 */
	@ApiField("study_id")
	private Long studyId;

	public void setDicomId(Long dicomId) {
		this.dicomId = dicomId;
	}
	public Long getDicomId( ) {
		return this.dicomId;
	}

	public void setParseErrorCount(Long parseErrorCount) {
		this.parseErrorCount = parseErrorCount;
	}
	public Long getParseErrorCount( ) {
		return this.parseErrorCount;
	}

	public void setParseResult(String parseResult) {
		this.parseResult = parseResult;
	}
	public String getParseResult( ) {
		return this.parseResult;
	}

	public void setStudyId(Long studyId) {
		this.studyId = studyId;
	}
	public Long getStudyId( ) {
		return this.studyId;
	}

}
