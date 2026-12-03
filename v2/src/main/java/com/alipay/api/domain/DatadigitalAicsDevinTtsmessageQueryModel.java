package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 客户查询线索有关的文本
 *
 * @author auto create
 * @since 1.0, 2026-11-26 21:18:00
 */
public class DatadigitalAicsDevinTtsmessageQueryModel extends AlipayObject {

	private static final long serialVersionUID = 5345347419676487583L;

	/**
	 * 通话ID，从通话记录中获取
	 */
	@ApiField("acid")
	private String acid;

	/**
	 * sip协议的call-id。做了sip对接的可以使用此参数查询
	 */
	@ApiField("sip_call_id")
	private String sipCallId;

	/**
	 * 租户实例id，必填，智能拓客平台分配
	 */
	@ApiField("tenant_id")
	private String tenantId;

	public String getAcid() {
		return this.acid;
	}
	public void setAcid(String acid) {
		this.acid = acid;
	}

	public String getSipCallId() {
		return this.sipCallId;
	}
	public void setSipCallId(String sipCallId) {
		this.sipCallId = sipCallId;
	}

	public String getTenantId() {
		return this.tenantId;
	}
	public void setTenantId(String tenantId) {
		this.tenantId = tenantId;
	}

}
