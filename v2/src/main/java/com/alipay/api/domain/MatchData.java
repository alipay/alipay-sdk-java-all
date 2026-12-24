package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-12-10 19:18:07
 */
public class MatchData extends AlipayObject {

	private static final long serialVersionUID = 7175481544973723629L;

	/**
	 * 内部数据ID
	 */
	@ApiField("inner_id")
	private String innerId;

	/**
	 * 三方原始数据ID
	 */
	@ApiField("original_id")
	private String originalId;

	public String getInnerId() {
		return this.innerId;
	}
	public void setInnerId(String innerId) {
		this.innerId = innerId;
	}

	public String getOriginalId() {
		return this.originalId;
	}
	public void setOriginalId(String originalId) {
		this.originalId = originalId;
	}

}
