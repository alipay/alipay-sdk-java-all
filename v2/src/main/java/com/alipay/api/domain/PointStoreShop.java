package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-12-11 13:55:33
 */
public class PointStoreShop extends AlipayObject {

	private static final long serialVersionUID = 2414314974562582456L;

	/**
	 * 门店所属的授权商场ID。
	 */
	@ApiField("mall_id")
	private String mallId;

	/**
	 * 圈店宝物理门店ID。
	 */
	@ApiField("physics_shop_id")
	private String physicsShopId;

	/**
	 * 计划内门店名称。
	 */
	@ApiField("shop_name")
	private String shopName;

	/**
	 * 计划内门店编号。
	 */
	@ApiField("store_no")
	private String storeNo;

	public String getMallId() {
		return this.mallId;
	}
	public void setMallId(String mallId) {
		this.mallId = mallId;
	}

	public String getPhysicsShopId() {
		return this.physicsShopId;
	}
	public void setPhysicsShopId(String physicsShopId) {
		this.physicsShopId = physicsShopId;
	}

	public String getShopName() {
		return this.shopName;
	}
	public void setShopName(String shopName) {
		this.shopName = shopName;
	}

	public String getStoreNo() {
		return this.storeNo;
	}
	public void setStoreNo(String storeNo) {
		this.storeNo = storeNo;
	}

}
