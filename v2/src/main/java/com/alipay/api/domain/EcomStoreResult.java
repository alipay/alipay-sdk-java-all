package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 数据明细
 *
 * @author auto create
 * @since 1.0, 2026-11-12 15:07:56
 */
public class EcomStoreResult extends AlipayObject {

	private static final long serialVersionUID = 1173676787527378698L;

	/**
	 * 近12个月所有店铺销售额总和（万元）
	 */
	@ApiField("sales_amount_12_m")
	private String salesAmount12M;

	/**
	 * 近12个月所有店铺销售量总和（件）
	 */
	@ApiField("sales_volume_12_m")
	private String salesVolume12M;

	/**
	 * 店铺数量
	 */
	@ApiField("shop_count")
	private String shopCount;

	/**
	 * null
	 */
	@ApiListField("shop_list")
	@ApiField("ecom_store_info")
	private List<EcomStoreInfo> shopList;

	/**
	 * 法人名下店铺超过100家时，由于数据量巨大会进行数据截取，返回前100家店铺数据。"1"：截断；"0"：未截断
	 */
	@ApiField("truncated_flag")
	private String truncatedFlag;

	public String getSalesAmount12M() {
		return this.salesAmount12M;
	}
	public void setSalesAmount12M(String salesAmount12M) {
		this.salesAmount12M = salesAmount12M;
	}

	public String getSalesVolume12M() {
		return this.salesVolume12M;
	}
	public void setSalesVolume12M(String salesVolume12M) {
		this.salesVolume12M = salesVolume12M;
	}

	public String getShopCount() {
		return this.shopCount;
	}
	public void setShopCount(String shopCount) {
		this.shopCount = shopCount;
	}

	public List<EcomStoreInfo> getShopList() {
		return this.shopList;
	}
	public void setShopList(List<EcomStoreInfo> shopList) {
		this.shopList = shopList;
	}

	public String getTruncatedFlag() {
		return this.truncatedFlag;
	}
	public void setTruncatedFlag(String truncatedFlag) {
		this.truncatedFlag = truncatedFlag;
	}

}
