package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 展示内容
 *
 * @author auto create
 * @since 1.0, 2026-11-11 10:58:00
 */
public class HudMarketItem extends AlipayObject {

	private static final long serialVersionUID = 7221829443568611897L;

	/**
	 * 带符号涨跌幅文本，如 +1.23%、-0.45%；取不到时为 ""
	 */
	@ApiField("change_rate_text")
	private String changeRateText;

	/**
	 * 时间
	 */
	@ApiField("data_time")
	private String dataTime;

	/**
	 * 标的编码
	 */
	@ApiField("item_code")
	private String itemCode;

	/**
	 * （行情上游名称优先于订阅名称）
	 */
	@ApiField("name")
	private String name;

	/**
	 * 现价 / 基金净值文本，如4060.97；取不到行情时为 ""；单位为元
	 */
	@ApiField("price_text")
	private String priceText;

	/**
	 * UP（涨跌幅>0）/ DOWN（<0）/ FLAT（缺值或 =0）
	 */
	@ApiField("trend")
	private String trend;

	/**
	 * STOCK  / FUND
	 */
	@ApiField("type")
	private String type;

	public String getChangeRateText() {
		return this.changeRateText;
	}
	public void setChangeRateText(String changeRateText) {
		this.changeRateText = changeRateText;
	}

	public String getDataTime() {
		return this.dataTime;
	}
	public void setDataTime(String dataTime) {
		this.dataTime = dataTime;
	}

	public String getItemCode() {
		return this.itemCode;
	}
	public void setItemCode(String itemCode) {
		this.itemCode = itemCode;
	}

	public String getName() {
		return this.name;
	}
	public void setName(String name) {
		this.name = name;
	}

	public String getPriceText() {
		return this.priceText;
	}
	public void setPriceText(String priceText) {
		this.priceText = priceText;
	}

	public String getTrend() {
		return this.trend;
	}
	public void setTrend(String trend) {
		this.trend = trend;
	}

	public String getType() {
		return this.type;
	}
	public void setType(String type) {
		this.type = type;
	}

}
