package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 数资平台档案管理系统资产接入接口
 *
 * @author auto create
 * @since 1.0, 2026-11-11 17:56:52
 */
public class AlipayDigitalmgmtAdassetsAssetsCreateModel extends AlipayObject {

	private static final long serialVersionUID = 4274781628134846619L;

	/**
	 * 系统名称
	 */
	@ApiField("app_code")
	private String appCode;

	/**
	 * 待推送资产List<AssetPushItem>
	 */
	@ApiField("assets")
	private AssetPushItem assets;

	/**
	 * 资产分类编码
	 */
	@ApiField("category")
	private String category;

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

	public AssetPushItem getAssets() {
		return this.assets;
	}
	public void setAssets(AssetPushItem assets) {
		this.assets = assets;
	}

	public String getCategory() {
		return this.category;
	}
	public void setCategory(String category) {
		this.category = category;
	}

	public String getTenantId() {
		return this.tenantId;
	}
	public void setTenantId(String tenantId) {
		this.tenantId = tenantId;
	}

}
