package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 人群身份认证数据模型
 *
 * @author auto create
 * @since 1.0, 2026-11-25 10:31:49
 */
public class CrowdIdentityAuthModel extends AlipayObject {

	private static final long serialVersionUID = 6125576354892445368L;

	/**
	 * isv人群认证方描述信息
	 */
	@ApiField("auth_provider")
	private String authProvider;

	/**
	 * 人群认证状态：AUTHENTICATED-已认证、UNAUTHENTICATED-未认证
	 */
	@ApiField("benefit_status")
	private String benefitStatus;

	/**
	 * 认证来源权益类型描述权益类型
	 */
	@ApiField("identification_type")
	private String identificationType;

	public String getAuthProvider() {
		return this.authProvider;
	}
	public void setAuthProvider(String authProvider) {
		this.authProvider = authProvider;
	}

	public String getBenefitStatus() {
		return this.benefitStatus;
	}
	public void setBenefitStatus(String benefitStatus) {
		this.benefitStatus = benefitStatus;
	}

	public String getIdentificationType() {
		return this.identificationType;
	}
	public void setIdentificationType(String identificationType) {
		this.identificationType = identificationType;
	}

}
