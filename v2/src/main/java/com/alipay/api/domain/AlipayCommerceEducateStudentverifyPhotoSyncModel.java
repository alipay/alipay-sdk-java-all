package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 学生认证照片同步
 *
 * @author auto create
 * @since 1.0, 2026-11-12 15:37:57
 */
public class AlipayCommerceEducateStudentverifyPhotoSyncModel extends AlipayObject {

	private static final long serialVersionUID = 7631359119866972545L;

	/**
	 * 宿主小程序 ID
	 */
	@ApiField("isv_app_id")
	private String isvAppId;

	/**
	 * 学生 ID（省码 2 位 + 全省统一学号）
	 */
	@ApiField("out_student_id")
	private String outStudentId;

	/**
	 * 注册底片地址AFTS _URL 当前字段已废弃(该字段有数据泄漏风险，安全组要求废弃，已采用新字段process_file_id代替)
	 */
	@ApiField("photo_url")
	@Deprecated
	private String photoUrl;

	/**
	 * 注册底片地址AFTS的FileID
	 */
	@ApiField("process_file_id")
	private String processFileId;

	public String getIsvAppId() {
		return this.isvAppId;
	}
	public void setIsvAppId(String isvAppId) {
		this.isvAppId = isvAppId;
	}

	public String getOutStudentId() {
		return this.outStudentId;
	}
	public void setOutStudentId(String outStudentId) {
		this.outStudentId = outStudentId;
	}

	public String getPhotoUrl() {
		return this.photoUrl;
	}
	public void setPhotoUrl(String photoUrl) {
		this.photoUrl = photoUrl;
	}

	public String getProcessFileId() {
		return this.processFileId;
	}
	public void setProcessFileId(String processFileId) {
		this.processFileId = processFileId;
	}

}
