package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.msaas.mediarecog.aivisionrecg.activationcode.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-14 14:33:02
 */
public class AlipayMsaasMediarecogAivisionrecgActivationcodeQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 2591321379118115687L;

	/** 
	 * 全量激活码 JSON 文件的 AFTS 公网 https 链接
	 */
	@ApiField("file_url")
	private String fileUrl;

	/** 
	 * 格式 yyyy-MM-dd HH:mm:ss
	 */
	@ApiField("generate_time")
	private String generateTime;

	/** 
	 * 激活码总数
	 */
	@ApiField("total_count")
	private Long totalCount;

	public void setFileUrl(String fileUrl) {
		this.fileUrl = fileUrl;
	}
	public String getFileUrl( ) {
		return this.fileUrl;
	}

	public void setGenerateTime(String generateTime) {
		this.generateTime = generateTime;
	}
	public String getGenerateTime( ) {
		return this.generateTime;
	}

	public void setTotalCount(Long totalCount) {
		this.totalCount = totalCount;
	}
	public Long getTotalCount( ) {
		return this.totalCount;
	}

}
