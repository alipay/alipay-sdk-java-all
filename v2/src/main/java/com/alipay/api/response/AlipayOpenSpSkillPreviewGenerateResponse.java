package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.open.sp.skill.preview.generate response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-17 10:57:58
 */
public class AlipayOpenSpSkillPreviewGenerateResponse extends AlipayResponse {

	private static final long serialVersionUID = 8895833867525424563L;

	/** 
	 * SKILL能力编码
	 */
	@ApiField("ability_code")
	private String abilityCode;

	/** 
	 * SKILL版本号
	 */
	@ApiField("ability_version")
	private String abilityVersion;

	/** 
	 * 剩余有效秒数
	 */
	@ApiField("expire_seconds")
	private String expireSeconds;

	/** 
	 * 到期时间戳
	 */
	@ApiField("expire_time")
	private String expireTime;

	/** 
	 * 预览链接
	 */
	@ApiField("preview_url")
	private String previewUrl;

	/** 
	 * 二维码图片URL
	 */
	@ApiField("qr_code_url")
	private String qrCodeUrl;

	public void setAbilityCode(String abilityCode) {
		this.abilityCode = abilityCode;
	}
	public String getAbilityCode( ) {
		return this.abilityCode;
	}

	public void setAbilityVersion(String abilityVersion) {
		this.abilityVersion = abilityVersion;
	}
	public String getAbilityVersion( ) {
		return this.abilityVersion;
	}

	public void setExpireSeconds(String expireSeconds) {
		this.expireSeconds = expireSeconds;
	}
	public String getExpireSeconds( ) {
		return this.expireSeconds;
	}

	public void setExpireTime(String expireTime) {
		this.expireTime = expireTime;
	}
	public String getExpireTime( ) {
		return this.expireTime;
	}

	public void setPreviewUrl(String previewUrl) {
		this.previewUrl = previewUrl;
	}
	public String getPreviewUrl( ) {
		return this.previewUrl;
	}

	public void setQrCodeUrl(String qrCodeUrl) {
		this.qrCodeUrl = qrCodeUrl;
	}
	public String getQrCodeUrl( ) {
		return this.qrCodeUrl;
	}

}
