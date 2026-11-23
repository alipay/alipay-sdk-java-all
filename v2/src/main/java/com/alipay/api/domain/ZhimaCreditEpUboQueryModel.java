package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 受益所有人信息查询服务
 *
 * @author auto create
 * @since 1.0, 2026-11-04 12:38:00
 */
public class ZhimaCreditEpUboQueryModel extends AlipayObject {

	private static final long serialVersionUID = 6181797788351582173L;

	/**
	 * 只支持传统一社会信用代码
	 */
	@ApiField("company_key")
	private String companyKey;

	/**
	 * 产品码
	 */
	@ApiField("product_code")
	private String productCode;

	public String getCompanyKey() {
		return this.companyKey;
	}
	public void setCompanyKey(String companyKey) {
		this.companyKey = companyKey;
	}

	public String getProductCode() {
		return this.productCode;
	}
	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}

}
