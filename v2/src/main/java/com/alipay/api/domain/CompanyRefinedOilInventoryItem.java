package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 成品油库存响应项，与产品层同名POJO对应
 *
 * @author auto create
 * @since 1.0, 2026-11-16 13:46:19
 */
public class CompanyRefinedOilInventoryItem extends AlipayObject {

	private static final long serialVersionUID = 1285121436768281946L;

	/**
	 * 已下载未使用余额，单位为升，支持小数。
	 */
	@ApiField("downloaded_not_used_quantity_l")
	private String downloadedNotUsedQuantityL;

	/**
	 * 已下载量，单位为升，支持小数。
	 */
	@ApiField("downloaded_quantity_l")
	private String downloadedQuantityL;

	/**
	 * 已提交且确认尚未扣减的在途用量，单位为升，支持小数。
	 */
	@ApiField("in_transit_quantity_l")
	private String inTransitQuantityL;

	/**
	 * 成品油税收分类名称，如汽油、柴油，不是92号、95号等商品名称。
	 */
	@ApiField("item_category_name")
	private String itemCategoryName;

	/**
	 * 19位完整成品油税收分类编码。
	 */
	@ApiField("item_tax_code")
	private String itemTaxCode;

	/**
	 * LOCK表示锁定，UNLOCK表示未锁定。
	 */
	@ApiField("lock_flag")
	private String lockFlag;

	/**
	 * 余额扣除在途后的可退量，单位为升，支持小数。
	 */
	@ApiField("returnable_quantity_l")
	private String returnableQuantityL;

	/**
	 * 税局记录的该油品库存总数量，单位为升，支持小数。字段后缀_l表示升（litre）。
	 */
	@ApiField("total_quantity_l")
	private String totalQuantityL;

	/**
	 * 税局侧尚可下载的该油品库存数量，单位为升，支持小数。这里的可用指可从税局下载，并非已下载未使用余额；字段后缀_l表示升（litre）。
	 */
	@ApiField("usable_quantity_l")
	private String usableQuantityL;

	public String getDownloadedNotUsedQuantityL() {
		return this.downloadedNotUsedQuantityL;
	}
	public void setDownloadedNotUsedQuantityL(String downloadedNotUsedQuantityL) {
		this.downloadedNotUsedQuantityL = downloadedNotUsedQuantityL;
	}

	public String getDownloadedQuantityL() {
		return this.downloadedQuantityL;
	}
	public void setDownloadedQuantityL(String downloadedQuantityL) {
		this.downloadedQuantityL = downloadedQuantityL;
	}

	public String getInTransitQuantityL() {
		return this.inTransitQuantityL;
	}
	public void setInTransitQuantityL(String inTransitQuantityL) {
		this.inTransitQuantityL = inTransitQuantityL;
	}

	public String getItemCategoryName() {
		return this.itemCategoryName;
	}
	public void setItemCategoryName(String itemCategoryName) {
		this.itemCategoryName = itemCategoryName;
	}

	public String getItemTaxCode() {
		return this.itemTaxCode;
	}
	public void setItemTaxCode(String itemTaxCode) {
		this.itemTaxCode = itemTaxCode;
	}

	public String getLockFlag() {
		return this.lockFlag;
	}
	public void setLockFlag(String lockFlag) {
		this.lockFlag = lockFlag;
	}

	public String getReturnableQuantityL() {
		return this.returnableQuantityL;
	}
	public void setReturnableQuantityL(String returnableQuantityL) {
		this.returnableQuantityL = returnableQuantityL;
	}

	public String getTotalQuantityL() {
		return this.totalQuantityL;
	}
	public void setTotalQuantityL(String totalQuantityL) {
		this.totalQuantityL = totalQuantityL;
	}

	public String getUsableQuantityL() {
		return this.usableQuantityL;
	}
	public void setUsableQuantityL(String usableQuantityL) {
		this.usableQuantityL = usableQuantityL;
	}

}
