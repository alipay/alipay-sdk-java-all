package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.fund.expandindirect.image.upload response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-17 19:08:00
 */
public class AlipayFundExpandindirectImageUploadResponse extends AlipayResponse {

	private static final long serialVersionUID = 6243291365595195293L;

	/** 
	 * 文件在平台上传的标识，比如oss的key
	 */
	@ApiField("image_id")
	private String imageId;

	public void setImageId(String imageId) {
		this.imageId = imageId;
	}
	public String getImageId( ) {
		return this.imageId;
	}

}
