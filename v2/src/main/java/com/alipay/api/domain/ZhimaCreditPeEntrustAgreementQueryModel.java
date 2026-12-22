package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 知托付前置协议查询
 *
 * @author auto create
 * @since 1.0, 2026-12-14 21:08:01
 */
public class ZhimaCreditPeEntrustAgreementQueryModel extends AlipayObject {

	private static final long serialVersionUID = 6158723546143788527L;

	/**
	 * 商户申请的信用服务唯一标识
	 */
	@ApiField("zm_service_id")
	private String zmServiceId;

	public String getZmServiceId() {
		return this.zmServiceId;
	}
	public void setZmServiceId(String zmServiceId) {
		this.zmServiceId = zmServiceId;
	}

}
