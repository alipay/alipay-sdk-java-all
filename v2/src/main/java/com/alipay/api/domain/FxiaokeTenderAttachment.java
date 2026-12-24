package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-12-11 10:38:05
 */
public class FxiaokeTenderAttachment extends AlipayObject {

	private static final long serialVersionUID = 5318781127969439222L;

	/**
	 * 文件字节数
	 */
	@ApiField("byte_size")
	private Long byteSize;

	/**
	 * 文件名
	 */
	@ApiField("file_name")
	private String fileName;

	/**
	 * 来源附件标识
	 */
	@ApiField("source_attachment_id")
	private String sourceAttachmentId;

	/**
	 * 归档时使用的短期有效 HTTPS 下载地址
	 */
	@ApiField("source_download_url")
	private String sourceDownloadUrl;

	public Long getByteSize() {
		return this.byteSize;
	}
	public void setByteSize(Long byteSize) {
		this.byteSize = byteSize;
	}

	public String getFileName() {
		return this.fileName;
	}
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getSourceAttachmentId() {
		return this.sourceAttachmentId;
	}
	public void setSourceAttachmentId(String sourceAttachmentId) {
		this.sourceAttachmentId = sourceAttachmentId;
	}

	public String getSourceDownloadUrl() {
		return this.sourceDownloadUrl;
	}
	public void setSourceDownloadUrl(String sourceDownloadUrl) {
		this.sourceDownloadUrl = sourceDownloadUrl;
	}

}
