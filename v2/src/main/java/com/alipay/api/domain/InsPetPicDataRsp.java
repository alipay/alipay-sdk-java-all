package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-12-18 17:48:06
 */
public class InsPetPicDataRsp extends AlipayObject {

	private static final long serialVersionUID = 6512687642561867881L;

	/**
	 * 核验通过的文件url
	 */
	@ApiField("file_url")
	private String fileUrl;

	/**
	 * 照片类型
	 */
	@ApiField("image_type")
	private String imageType;

	public String getFileUrl() {
		return this.fileUrl;
	}
	public void setFileUrl(String fileUrl) {
		this.fileUrl = fileUrl;
	}

	public String getImageType() {
		return this.imageType;
	}
	public void setImageType(String imageType) {
		this.imageType = imageType;
	}

}
