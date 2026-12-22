package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.ins.pet.userprofile.detect response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-18 17:41:56
 */
public class AlipayInsPetUserprofileDetectResponse extends AlipayResponse {

	private static final long serialVersionUID = 4669613311879336413L;

	/** 
	 * 是否存在档案
	 */
	@ApiField("has_profile")
	private Boolean hasProfile;

	public void setHasProfile(Boolean hasProfile) {
		this.hasProfile = hasProfile;
	}
	public Boolean getHasProfile( ) {
		return this.hasProfile;
	}

}
