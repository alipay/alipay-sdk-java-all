package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 服务商代商户生成扫码预览接口
 *
 * @author auto create
 * @since 1.0, 2026-11-17 10:57:58
 */
public class AlipayOpenSpSkillPreviewGenerateModel extends AlipayObject {

	private static final long serialVersionUID = 8272794158534672578L;

	/**
	 * SKILL能力编码
	 */
	@ApiField("ability_code")
	private String abilityCode;

	/**
	 * SKILL版本号，不传默认最新版本
	 */
	@ApiField("ability_version")
	private String abilityVersion;

	/**
	 * 服务商名下操作员
	 */
	@ApiField("operator_account")
	private String operatorAccount;

	/**
	 * 预览二维码有效时长,默认最大300秒
	 */
	@ApiField("timeout_seconds")
	private String timeoutSeconds;

	public String getAbilityCode() {
		return this.abilityCode;
	}
	public void setAbilityCode(String abilityCode) {
		this.abilityCode = abilityCode;
	}

	public String getAbilityVersion() {
		return this.abilityVersion;
	}
	public void setAbilityVersion(String abilityVersion) {
		this.abilityVersion = abilityVersion;
	}

	public String getOperatorAccount() {
		return this.operatorAccount;
	}
	public void setOperatorAccount(String operatorAccount) {
		this.operatorAccount = operatorAccount;
	}

	public String getTimeoutSeconds() {
		return this.timeoutSeconds;
	}
	public void setTimeoutSeconds(String timeoutSeconds) {
		this.timeoutSeconds = timeoutSeconds;
	}

}
