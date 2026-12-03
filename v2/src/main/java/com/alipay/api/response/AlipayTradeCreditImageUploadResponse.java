package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.trade.credit.image.upload response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-26 17:06:28
 */
public class AlipayTradeCreditImageUploadResponse extends AlipayResponse {

	private static final long serialVersionUID = 5578171492522515592L;

	/** 
	 * 文件的地址
	 */
	@ApiField("file_id")
	private String fileId;

	public void setFileId(String fileId) {
		this.fileId = fileId;
	}
	public String getFileId( ) {
		return this.fileId;
	}

}
