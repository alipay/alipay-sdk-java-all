package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 资产落库身份（资产级，可覆盖通用身份；为空以通用为准，不为空以此处为准）
 *
 * @author auto create
 * @since 1.0, 2026-10-30 14:27:58
 */
public class IngestIdentity extends AlipayObject {

	private static final long serialVersionUID = 3667865389389513781L;

	/**
	 * 系统名称code
	 */
	@ApiField("app_code")
	private String appCode;

	/**
	 * 分类编码
	 */
	@ApiField("category")
	private String category;

	/**
	 * 完整分类编码
	 */
	@ApiField("full_business_code")
	private String fullBusinessCode;

	/**
	 * 租户ID
	 */
	@ApiField("tenant_id")
	private String tenantId;

	public String getAppCode() {
		return this.appCode;
	}
	public void setAppCode(String appCode) {
		this.appCode = appCode;
	}

	public String getCategory() {
		return this.category;
	}
	public void setCategory(String category) {
		this.category = category;
	}

	public String getFullBusinessCode() {
		return this.fullBusinessCode;
	}
	public void setFullBusinessCode(String fullBusinessCode) {
		this.fullBusinessCode = fullBusinessCode;
	}

	public String getTenantId() {
		return this.tenantId;
	}
	public void setTenantId(String tenantId) {
		this.tenantId = tenantId;
	}

}
