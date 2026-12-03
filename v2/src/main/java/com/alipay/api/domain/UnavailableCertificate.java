package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-11-03 20:32:57
 */
public class UnavailableCertificate extends AlipayObject {

	private static final long serialVersionUID = 2656178643967121583L;

	/**
	 * 凭证ID
	 */
	@ApiField("certificate_id")
	private String certificateId;

	/**
	 * 不可用原因
	 */
	@ApiField("reason")
	private String reason;

	public String getCertificateId() {
		return this.certificateId;
	}
	public void setCertificateId(String certificateId) {
		this.certificateId = certificateId;
	}

	public String getReason() {
		return this.reason;
	}
	public void setReason(String reason) {
		this.reason = reason;
	}

}
