package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: anttech.oceanbase.passinfo.revoke response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-24 10:58:03
 */
public class AnttechOceanbasePassinfoRevokeResponse extends AlipayResponse {

	private static final long serialVersionUID = 1792279241185376151L;

	/** 
	 * 主站已完成当前会话撤销处理。返回布尔值 true 表示会话已撤销或此前已不存在
	 */
	@ApiField("revoked")
	private Boolean revoked;

	public void setRevoked(Boolean revoked) {
		this.revoked = revoked;
	}
	public Boolean getRevoked( ) {
		return this.revoked;
	}

}
