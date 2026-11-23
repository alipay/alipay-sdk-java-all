package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-10-10 11:42:57
 */
public class MerchantCardTemplateTechnicianPrice extends AlipayObject {

	private static final long serialVersionUID = 7682577347839944285L;

	/**
	 * null
	 */
	@ApiListField("date_price_list")
	@ApiField("merchant_card_template_price_date")
	private List<MerchantCardTemplatePriceDate> datePriceList;

	/**
	 * 手艺人基础原价，单位为分；如传入，不得小于售价。
	 */
	@ApiField("original_price")
	private Long originalPrice;

	/**
	 * 手艺人基础售价，单位为分。
	 */
	@ApiField("sale_price")
	private Long salePrice;

	/**
	 * 手艺人ID
	 */
	@ApiField("technician_id")
	private String technicianId;

	/**
	 * null
	 */
	@ApiListField("week_price_list")
	@ApiField("merchant_card_template_price_week")
	private List<MerchantCardTemplatePriceWeek> weekPriceList;

	public List<MerchantCardTemplatePriceDate> getDatePriceList() {
		return this.datePriceList;
	}
	public void setDatePriceList(List<MerchantCardTemplatePriceDate> datePriceList) {
		this.datePriceList = datePriceList;
	}

	public Long getOriginalPrice() {
		return this.originalPrice;
	}
	public void setOriginalPrice(Long originalPrice) {
		this.originalPrice = originalPrice;
	}

	public Long getSalePrice() {
		return this.salePrice;
	}
	public void setSalePrice(Long salePrice) {
		this.salePrice = salePrice;
	}

	public String getTechnicianId() {
		return this.technicianId;
	}
	public void setTechnicianId(String technicianId) {
		this.technicianId = technicianId;
	}

	public List<MerchantCardTemplatePriceWeek> getWeekPriceList() {
		return this.weekPriceList;
	}
	public void setWeekPriceList(List<MerchantCardTemplatePriceWeek> weekPriceList) {
		this.weekPriceList = weekPriceList;
	}

}
