package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.domain.CostDistributionOcrResultNode;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.social.base.lifecreation.shortplay.create response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-12 16:53:01
 */
public class AlipaySocialBaseLifecreationShortplayCreateResponse extends AlipayResponse {

	private static final long serialVersionUID = 4194839571573922263L;

	/** 
	 * 短剧唯一标识（剧库ID）
	 */
	@ApiField("album_id")
	private String albumId;

	/** 
	 * 成本分布图片识别结果（仅识别执行成功时填充；未传 cost_distribution 时为 null）
	 */
	@ApiField("cost_distribution_ocr_result")
	private CostDistributionOcrResultNode costDistributionOcrResult;

	/** 
	 * 版本
	 */
	@ApiField("lib_version")
	private Long libVersion;

	public void setAlbumId(String albumId) {
		this.albumId = albumId;
	}
	public String getAlbumId( ) {
		return this.albumId;
	}

	public void setCostDistributionOcrResult(CostDistributionOcrResultNode costDistributionOcrResult) {
		this.costDistributionOcrResult = costDistributionOcrResult;
	}
	public CostDistributionOcrResultNode getCostDistributionOcrResult( ) {
		return this.costDistributionOcrResult;
	}

	public void setLibVersion(Long libVersion) {
		this.libVersion = libVersion;
	}
	public Long getLibVersion( ) {
		return this.libVersion;
	}

}
