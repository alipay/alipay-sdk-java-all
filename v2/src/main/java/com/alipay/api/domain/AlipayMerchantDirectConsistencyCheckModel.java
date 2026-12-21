package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 证件号一致性核验接口
 *
 * @author auto create
 * @since 1.0, 2026-12-20 14:30:21
 */
public class AlipayMerchantDirectConsistencyCheckModel extends AlipayObject {

	private static final long serialVersionUID = 1639362916892527716L;

	/**
	 * 企业或个人的证照号,例如企业传统一社会信用代码/营业执照号，个人传身份证号
	 */
	@ApiField("cert_no")
	private String certNo;

	/**
	 * 支付宝用户的userId。
	 */
	@ApiField("user_id")
	private String userId;

	public String getCertNo() {
		return this.certNo;
	}
	public void setCertNo(String certNo) {
		this.certNo = certNo;
	}

	public String getUserId() {
		return this.userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}

}
