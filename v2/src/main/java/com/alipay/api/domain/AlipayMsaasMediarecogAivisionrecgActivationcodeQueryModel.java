package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 服务商批量查询AI秤激活码
 *
 * @author auto create
 * @since 1.0, 2026-12-14 14:33:02
 */
public class AlipayMsaasMediarecogAivisionrecgActivationcodeQueryModel extends AlipayObject {

	private static final long serialVersionUID = 6475757177861868495L;

	/**
	 * 服务商ID
	 */
	@ApiField("isv_id")
	private String isvId;

	/**
	 * 服务商名称
	 */
	@ApiField("isv_name")
	private String isvName;

	public String getIsvId() {
		return this.isvId;
	}
	public void setIsvId(String isvId) {
		this.isvId = isvId;
	}

	public String getIsvName() {
		return this.isvName;
	}
	public void setIsvName(String isvName) {
		this.isvName = isvName;
	}

}
