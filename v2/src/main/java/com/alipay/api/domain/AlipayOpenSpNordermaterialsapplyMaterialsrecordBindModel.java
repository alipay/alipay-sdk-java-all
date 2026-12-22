package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 门店换绑
 *
 * @author auto create
 * @since 1.0, 2026-12-18 13:53:06
 */
public class AlipayOpenSpNordermaterialsapplyMaterialsrecordBindModel extends AlipayObject {

	private static final long serialVersionUID = 3743723497244694593L;

	/**
	 * 区县
	 */
	@ApiField("area")
	private String area;

	/**
	 * 城市
	 */
	@ApiField("city")
	private String city;

	/**
	 * 详细地址
	 */
	@ApiField("detail_address")
	private String detailAddress;

	/**
	 * 唯一标识一个门店的新ID
	 */
	@ApiField("new_shop_biz_id")
	private String newShopBizId;

	/**
	 * 省份
	 */
	@ApiField("province")
	private String province;

	/**
	 * 唯一标识一个门店
	 */
	@ApiField("shop_biz_id")
	private String shopBizId;

	/**
	 * 蚂蚁门店ID
	 */
	@ApiField("shop_id")
	private String shopId;

	/**
	 * 门店名称
	 */
	@ApiField("shop_name")
	private String shopName;

	public String getArea() {
		return this.area;
	}
	public void setArea(String area) {
		this.area = area;
	}

	public String getCity() {
		return this.city;
	}
	public void setCity(String city) {
		this.city = city;
	}

	public String getDetailAddress() {
		return this.detailAddress;
	}
	public void setDetailAddress(String detailAddress) {
		this.detailAddress = detailAddress;
	}

	public String getNewShopBizId() {
		return this.newShopBizId;
	}
	public void setNewShopBizId(String newShopBizId) {
		this.newShopBizId = newShopBizId;
	}

	public String getProvince() {
		return this.province;
	}
	public void setProvince(String province) {
		this.province = province;
	}

	public String getShopBizId() {
		return this.shopBizId;
	}
	public void setShopBizId(String shopBizId) {
		this.shopBizId = shopBizId;
	}

	public String getShopId() {
		return this.shopId;
	}
	public void setShopId(String shopId) {
		this.shopId = shopId;
	}

	public String getShopName() {
		return this.shopName;
	}
	public void setShopName(String shopName) {
		this.shopName = shopName;
	}

}
