package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-12-18 17:41:58
 */
public class InsPetPicDataReq extends AlipayObject {

	private static final long serialVersionUID = 4649557344242539719L;

	/**
	 * 文件id，通过上传接口获取
	 */
	@ApiField("file_id")
	private String fileId;

	/**
	 * 照片类型
	 */
	@ApiField("image_type")
	private String imageType;

	public String getFileId() {
		return this.fileId;
	}
	public void setFileId(String fileId) {
		this.fileId = fileId;
	}

	public String getImageType() {
		return this.imageType;
	}
	public void setImageType(String imageType) {
		this.imageType = imageType;
	}

}
