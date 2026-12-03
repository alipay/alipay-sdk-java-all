package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 户型信息
 *
 * @author auto create
 * @since 1.0, 2026-11-25 11:24:10
 */
public class HouseTypeData extends AlipayObject {

	private static final long serialVersionUID = 4497695218492967826L;

	/**
	 * 户型面积
	 */
	@ApiField("house_area")
	private String houseArea;

	/**
	 * 户型面积单位
	 */
	@ApiField("house_area_unit")
	private String houseAreaUnit;

	/**
	 * 户型相关描述
	 */
	@ApiField("house_type_desc")
	private String houseTypeDesc;

	/**
	 * 户型均价
	 */
	@ApiField("house_type_price")
	private HouseAveragePrice houseTypePrice;

	public String getHouseArea() {
		return this.houseArea;
	}
	public void setHouseArea(String houseArea) {
		this.houseArea = houseArea;
	}

	public String getHouseAreaUnit() {
		return this.houseAreaUnit;
	}
	public void setHouseAreaUnit(String houseAreaUnit) {
		this.houseAreaUnit = houseAreaUnit;
	}

	public String getHouseTypeDesc() {
		return this.houseTypeDesc;
	}
	public void setHouseTypeDesc(String houseTypeDesc) {
		this.houseTypeDesc = houseTypeDesc;
	}

	public HouseAveragePrice getHouseTypePrice() {
		return this.houseTypePrice;
	}
	public void setHouseTypePrice(HouseAveragePrice houseTypePrice) {
		this.houseTypePrice = houseTypePrice;
	}

}
