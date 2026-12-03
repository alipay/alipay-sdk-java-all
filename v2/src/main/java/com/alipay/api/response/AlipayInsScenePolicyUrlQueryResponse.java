package com.alipay.api.response;

import java.util.Date;
import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.ins.scene.policy.url.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-06 16:57:59
 */
public class AlipayInsScenePolicyUrlQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 2282757451355451158L;

	/** 
	 * 过期时间，格式:yyyy-MM-dd HH:mm:ss
	 */
	@ApiField("expiration")
	private Date expiration;

	/** 
	 * 保单详情url
	 */
	@ApiField("policy_url")
	private String policyUrl;

	public void setExpiration(Date expiration) {
		this.expiration = expiration;
	}
	public Date getExpiration( ) {
		return this.expiration;
	}

	public void setPolicyUrl(String policyUrl) {
		this.policyUrl = policyUrl;
	}
	public String getPolicyUrl( ) {
		return this.policyUrl;
	}

}
