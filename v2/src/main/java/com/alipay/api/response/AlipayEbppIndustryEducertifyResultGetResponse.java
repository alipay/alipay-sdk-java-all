package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.domain.OcrImage;
import com.alipay.api.domain.EduOcrResult;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.ebpp.industry.educertify.result.get response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-23 10:07:59
 */
public class AlipayEbppIndustryEducertifyResultGetResponse extends AlipayResponse {

	private static final long serialVersionUID = 4225673195875258974L;

	/** 
	 * 学历认证票据
	 */
	@ApiField("certify_token")
	private String certifyToken;

	/** 
	 * 学历图片信息
	 */
	@ApiField("ocr_image")
	private OcrImage ocrImage;

	/** 
	 * 学历认证结果
	 */
	@ApiField("ocr_result")
	private EduOcrResult ocrResult;

	public void setCertifyToken(String certifyToken) {
		this.certifyToken = certifyToken;
	}
	public String getCertifyToken( ) {
		return this.certifyToken;
	}

	public void setOcrImage(OcrImage ocrImage) {
		this.ocrImage = ocrImage;
	}
	public OcrImage getOcrImage( ) {
		return this.ocrImage;
	}

	public void setOcrResult(EduOcrResult ocrResult) {
		this.ocrResult = ocrResult;
	}
	public EduOcrResult getOcrResult( ) {
		return this.ocrResult;
	}

}
