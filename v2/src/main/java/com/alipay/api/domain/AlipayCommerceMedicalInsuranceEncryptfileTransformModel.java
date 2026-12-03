package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 文件加密传输
 *
 * @author auto create
 * @since 1.0, 2026-10-29 20:52:57
 */
public class AlipayCommerceMedicalInsuranceEncryptfileTransformModel extends AlipayObject {

	private static final long serialVersionUID = 8473756366246514483L;

	/**
	 * 业务类型
	 */
	@ApiField("biz_type")
	private String bizType;

	/**
	 * Base64格式文件内容经过加密后的字符串
	 */
	@ApiField("file_content_encrypt")
	private String fileContentEncrypt;

	/**
	 * 原始文件名称，以文件类型结尾且不含路径字符
	 */
	@ApiField("file_name")
	private String fileName;

	/**
	 * 文件大小，单位字节
	 */
	@ApiField("file_size")
	private Long fileSize;

	/**
	 * 文件类型
	 */
	@ApiField("file_type")
	private String fileType;

	/**
	 * 唯一标识本次请求
	 */
	@ApiField("request_no")
	private String requestNo;

	/**
	 * 场景标识
	 */
	@ApiField("scene")
	private String scene;

	/**
	 * 加密后的密钥
	 */
	@ApiField("secret_key")
	private String secretKey;

	/**
	 * 来源
	 */
	@ApiField("source")
	private String source;

	/**
	 * TPA编号
	 */
	@ApiField("tpa_id")
	private String tpaId;

	public String getBizType() {
		return this.bizType;
	}
	public void setBizType(String bizType) {
		this.bizType = bizType;
	}

	public String getFileContentEncrypt() {
		return this.fileContentEncrypt;
	}
	public void setFileContentEncrypt(String fileContentEncrypt) {
		this.fileContentEncrypt = fileContentEncrypt;
	}

	public String getFileName() {
		return this.fileName;
	}
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public Long getFileSize() {
		return this.fileSize;
	}
	public void setFileSize(Long fileSize) {
		this.fileSize = fileSize;
	}

	public String getFileType() {
		return this.fileType;
	}
	public void setFileType(String fileType) {
		this.fileType = fileType;
	}

	public String getRequestNo() {
		return this.requestNo;
	}
	public void setRequestNo(String requestNo) {
		this.requestNo = requestNo;
	}

	public String getScene() {
		return this.scene;
	}
	public void setScene(String scene) {
		this.scene = scene;
	}

	public String getSecretKey() {
		return this.secretKey;
	}
	public void setSecretKey(String secretKey) {
		this.secretKey = secretKey;
	}

	public String getSource() {
		return this.source;
	}
	public void setSource(String source) {
		this.source = source;
	}

	public String getTpaId() {
		return this.tpaId;
	}
	public void setTpaId(String tpaId) {
		this.tpaId = tpaId;
	}

}
