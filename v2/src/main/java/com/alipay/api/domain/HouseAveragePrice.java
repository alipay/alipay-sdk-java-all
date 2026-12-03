package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 房屋均价
 *
 * @author auto create
 * @since 1.0, 2026-11-25 11:24:10
 */
public class HouseAveragePrice extends AlipayObject {

	private static final long serialVersionUID = 5171591642724963522L;

	/**
	 * 房屋环比增长.2位小数、负增长-前缀
	 */
	@ApiField("mom_rate")
	private String momRate;

	/**
	 * 价格
	 */
	@ApiField("price")
	private String price;

	/**
	 * 房屋单价单位
	 */
	@ApiField("price_unit")
	private String priceUnit;

	/**
	 * 房屋同比增长。2位小数,负增长-前缀
	 */
	@ApiField("yoy_rate")
	private String yoyRate;

	public String getMomRate() {
		return this.momRate;
	}
	public void setMomRate(String momRate) {
		this.momRate = momRate;
	}

	public String getPrice() {
		return this.price;
	}
	public void setPrice(String price) {
		this.price = price;
	}

	public String getPriceUnit() {
		return this.priceUnit;
	}
	public void setPriceUnit(String priceUnit) {
		this.priceUnit = priceUnit;
	}

	public String getYoyRate() {
		return this.yoyRate;
	}
	public void setYoyRate(String yoyRate) {
		this.yoyRate = yoyRate;
	}

}
