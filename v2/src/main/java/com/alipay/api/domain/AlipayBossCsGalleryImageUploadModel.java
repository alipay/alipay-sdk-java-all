package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 多端文旅伴游多模态图库图片上传接口
 *
 * @author auto create
 * @since 1.0, 2026-12-21 21:23:01
 */
public class AlipayBossCsGalleryImageUploadModel extends AlipayObject {

	private static final long serialVersionUID = 8539382734252858672L;

	/**
	 * 展品别名
	 */
	@ApiField("alias")
	private String alias;

	/**
	 * 观音菩萨，三级分类
	 */
	@ApiField("exhibit")
	private String exhibit;

	/**
	 * 对应多模态后台图库id
	 */
	@ApiField("gallery_code")
	private String galleryCode;

	/**
	 * 图片链接
	 */
	@ApiField("image_url")
	private String imageUrl;

	/**
	 * 商户bian m，从后台读区
	 */
	@ApiField("merchant_code")
	private String merchantCode;

	/**
	 * 场馆名称，一级分类
	 */
	@ApiField("museum")
	private String museum;

	/**
	 * 产品编码
	 */
	@ApiField("product_code")
	private String productCode;

	/**
	 * 场馆区域，二级分类
	 */
	@ApiField("region")
	private String region;

	/**
	 * 一级租户非“杭州支付宝”时需要传
	 */
	@ApiField("tenant_id")
	private String tenantId;

	public String getAlias() {
		return this.alias;
	}
	public void setAlias(String alias) {
		this.alias = alias;
	}

	public String getExhibit() {
		return this.exhibit;
	}
	public void setExhibit(String exhibit) {
		this.exhibit = exhibit;
	}

	public String getGalleryCode() {
		return this.galleryCode;
	}
	public void setGalleryCode(String galleryCode) {
		this.galleryCode = galleryCode;
	}

	public String getImageUrl() {
		return this.imageUrl;
	}
	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}

	public String getMerchantCode() {
		return this.merchantCode;
	}
	public void setMerchantCode(String merchantCode) {
		this.merchantCode = merchantCode;
	}

	public String getMuseum() {
		return this.museum;
	}
	public void setMuseum(String museum) {
		this.museum = museum;
	}

	public String getProductCode() {
		return this.productCode;
	}
	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}

	public String getRegion() {
		return this.region;
	}
	public void setRegion(String region) {
		this.region = region;
	}

	public String getTenantId() {
		return this.tenantId;
	}
	public void setTenantId(String tenantId) {
		this.tenantId = tenantId;
	}

}
