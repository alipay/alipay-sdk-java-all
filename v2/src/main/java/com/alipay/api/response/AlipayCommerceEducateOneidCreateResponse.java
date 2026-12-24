package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.educate.oneid.create response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-09 13:38:02
 */
public class AlipayCommerceEducateOneidCreateResponse extends AlipayResponse {

	private static final long serialVersionUID = 6767687865397775145L;

	/** 
	 * 是否有可复用的历史同意记录。true 时直接查询，false 时拉起授权插件
	 */
	@ApiField("has_authorized")
	private Boolean hasAuthorized;

	/** 
	 * 生成用于后续请求的requestid
	 */
	@ApiField("request_id")
	private String requestId;

	public void setHasAuthorized(Boolean hasAuthorized) {
		this.hasAuthorized = hasAuthorized;
	}
	public Boolean getHasAuthorized( ) {
		return this.hasAuthorized;
	}

	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}
	public String getRequestId( ) {
		return this.requestId;
	}

}
