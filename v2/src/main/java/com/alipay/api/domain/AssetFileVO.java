package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 资产附件列表
 *
 * @author auto create
 * @since 1.0, 2026-11-19 15:14:33
 */
public class AssetFileVO extends AlipayObject {

	private static final long serialVersionUID = 4656394612851911427L;

	/**
	 * OSS桶名称
	 */
	@ApiField("bucket")
	private String bucket;

	/**
	 * OSS文件系统中的文件key
	 */
	@ApiField("file_key")
	private String fileKey;

	/**
	 * 文件MD5
	 */
	@ApiField("file_md_5")
	private String fileMd5;

	/**
	 * 四性检测需要
	 */
	@ApiField("file_sha_256")
	private String fileSha256;

	/**
	 * 文件大小（byte）
	 */
	@ApiField("file_size")
	private String fileSize;

	/**
	 * 文件来源类型，一般为OSS，接入资产前把文件传入数资平台OSS内，接入流程传参数
	 */
	@ApiField("file_type")
	private String fileType;

	/**
	 * 文件url
	 */
	@ApiField("file_url")
	private String fileUrl;

	/**
	 * 原始文件名称
	 */
	@ApiField("name")
	private String name;

	/**
	 * 四性检测里面需要 当前字段已废弃(更名为file_sha_256)
	 */
	@ApiField("sha_256")
	@Deprecated
	private String sha256;

	/**
	 * 附件排序号
	 */
	@ApiField("sort_order")
	private String sortOrder;

	public String getBucket() {
		return this.bucket;
	}
	public void setBucket(String bucket) {
		this.bucket = bucket;
	}

	public String getFileKey() {
		return this.fileKey;
	}
	public void setFileKey(String fileKey) {
		this.fileKey = fileKey;
	}

	public String getFileMd5() {
		return this.fileMd5;
	}
	public void setFileMd5(String fileMd5) {
		this.fileMd5 = fileMd5;
	}

	public String getFileSha256() {
		return this.fileSha256;
	}
	public void setFileSha256(String fileSha256) {
		this.fileSha256 = fileSha256;
	}

	public String getFileSize() {
		return this.fileSize;
	}
	public void setFileSize(String fileSize) {
		this.fileSize = fileSize;
	}

	public String getFileType() {
		return this.fileType;
	}
	public void setFileType(String fileType) {
		this.fileType = fileType;
	}

	public String getFileUrl() {
		return this.fileUrl;
	}
	public void setFileUrl(String fileUrl) {
		this.fileUrl = fileUrl;
	}

	public String getName() {
		return this.name;
	}
	public void setName(String name) {
		this.name = name;
	}

	public String getSha256() {
		return this.sha256;
	}
	public void setSha256(String sha256) {
		this.sha256 = sha256;
	}

	public String getSortOrder() {
		return this.sortOrder;
	}
	public void setSortOrder(String sortOrder) {
		this.sortOrder = sortOrder;
	}

}
