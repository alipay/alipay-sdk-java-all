package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-12-22 14:13:06
 */
public class ItemDetailInfoParam extends AlipayObject {

	private static final long serialVersionUID = 1366138727475543993L;

	/**
	 * null
	 */
	@ApiListField("detail_images")
	@ApiField("string")
	private List<String> detailImages;

	/**
	 * 主图url, 要求公网可访问, 展示在商品图片轮播
	 */
	@ApiField("main_image")
	private String mainImage;

	/**
	 * null
	 */
	@ApiListField("other_images")
	@ApiField("string")
	private List<String> otherImages;

	/**
	 * 商品编码
	 */
	@ApiField("sku_code")
	private String skuCode;

	/**
	 * 是否紧急提审, 紧急提审审核更快, 不可无差别紧急提审, 非必要不紧急
	 */
	@ApiField("urgent")
	private Boolean urgent;

	public List<String> getDetailImages() {
		return this.detailImages;
	}
	public void setDetailImages(List<String> detailImages) {
		this.detailImages = detailImages;
	}

	public String getMainImage() {
		return this.mainImage;
	}
	public void setMainImage(String mainImage) {
		this.mainImage = mainImage;
	}

	public List<String> getOtherImages() {
		return this.otherImages;
	}
	public void setOtherImages(List<String> otherImages) {
		this.otherImages = otherImages;
	}

	public String getSkuCode() {
		return this.skuCode;
	}
	public void setSkuCode(String skuCode) {
		this.skuCode = skuCode;
	}

	public Boolean getUrgent() {
		return this.urgent;
	}
	public void setUrgent(Boolean urgent) {
		this.urgent = urgent;
	}

}
