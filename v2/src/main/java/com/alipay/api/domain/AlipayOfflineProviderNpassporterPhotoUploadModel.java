package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 用户照片上传
 *
 * @author auto create
 * @since 1.0, 2026-11-12 11:52:58
 */
public class AlipayOfflineProviderNpassporterPhotoUploadModel extends AlipayObject {

	private static final long serialVersionUID = 7528812143238119359L;

	/**
	 * encrypted=true 是加密的证件号，false是明文证件号
	 */
	@ApiField("cert_no")
	private String certNo;

	/**
	 * 是否加密
	 */
	@ApiField("encrypted")
	private Boolean encrypted;

	/**
	 * 支付宝用户openid
	 */
	@ApiField("open_id")
	private String openId;

	/**
	 * encrypted=true 是加密的照片url，false是明文照片url
	 */
	@ApiField("photo_url")
	private String photoUrl;

	/**
	 * 支付宝用户id
	 */
	@ApiField("user_id")
	private String userId;

	public String getCertNo() {
		return this.certNo;
	}
	public void setCertNo(String certNo) {
		this.certNo = certNo;
	}

	public Boolean getEncrypted() {
		return this.encrypted;
	}
	public void setEncrypted(Boolean encrypted) {
		this.encrypted = encrypted;
	}

	public String getOpenId() {
		return this.openId;
	}
	public void setOpenId(String openId) {
		this.openId = openId;
	}

	public String getPhotoUrl() {
		return this.photoUrl;
	}
	public void setPhotoUrl(String photoUrl) {
		this.photoUrl = photoUrl;
	}

	public String getUserId() {
		return this.userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}

}
