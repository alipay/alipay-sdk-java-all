package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * oneid查询接口
 *
 * @author auto create
 * @since 1.0, 2026-12-09 13:36:05
 */
public class AlipayCommerceEducateOneidQueryModel extends AlipayObject {

	private static final long serialVersionUID = 7454189493537547298L;

	/**
	 * 用户查询oneid的requestid
	 */
	@ApiField("request_id")
	private String requestId;

	public String getRequestId() {
		return this.requestId;
	}
	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}

}
