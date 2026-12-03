package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.domain.CrowdIdentityAuthModel;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.transport.crowdidentity.send response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-25 10:38:02
 */
public class AlipayCommerceTransportCrowdidentitySendResponse extends AlipayResponse {

	private static final long serialVersionUID = 8285778783689427196L;

	/** 
	 * 人群身份认证数据
	 */
	@ApiField("crowd_identity_auth_data")
	private CrowdIdentityAuthModel crowdIdentityAuthData;

	public void setCrowdIdentityAuthData(CrowdIdentityAuthModel crowdIdentityAuthData) {
		this.crowdIdentityAuthData = crowdIdentityAuthData;
	}
	public CrowdIdentityAuthModel getCrowdIdentityAuthData( ) {
		return this.crowdIdentityAuthData;
	}

}
