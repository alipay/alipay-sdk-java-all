package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 数资平台档案管理系统资产接入接口
 *
 * @author auto create
 * @since 1.0, 2026-11-19 15:18:00
 */
public class AlipayDigitalmgmtAdassetsAssetsCreateModel extends AlipayObject {

	private static final long serialVersionUID = 6277868653516463724L;

	/**
	 * 系统名称
	 */
	@ApiField("app_code")
	private String appCode;

	/**
	 * null
	 */
	@ApiListField("asset_list")
	@ApiField("asset_push_item")
	private List<AssetPushItem> assetList;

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

	public List<AssetPushItem> getAssetList() {
		return this.assetList;
	}
	public void setAssetList(List<AssetPushItem> assetList) {
		this.assetList = assetList;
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
