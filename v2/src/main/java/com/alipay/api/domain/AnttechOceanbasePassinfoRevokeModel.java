package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 撤销主站当前登录态
 *
 * @author auto create
 * @since 1.0, 2026-12-24 10:47:16
 */
public class AnttechOceanbasePassinfoRevokeModel extends AlipayObject {

	private static final long serialVersionUID = 5219481624431271159L;

	/**
	 * 主站登录凭证
	 */
	@ApiField("ob_auth_token")
	private String obAuthToken;

	public String getObAuthToken() {
		return this.obAuthToken;
	}
	public void setObAuthToken(String obAuthToken) {
		this.obAuthToken = obAuthToken;
	}

}
