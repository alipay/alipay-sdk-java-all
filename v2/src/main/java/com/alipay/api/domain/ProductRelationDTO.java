package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-11-06 16:56:26
 */
public class ProductRelationDTO extends AlipayObject {

	private static final long serialVersionUID = 4682691893643522974L;

	/**
	 * BANNER挂件
	 */
	@ApiField("display_scene")
	private String displayScene;

	/**
	 * 商品ID，淘宝/神券商品itemId
	 */
	@ApiField("product_id")
	private String productId;

	/**
	 * 商品类型
	 */
	@ApiField("product_type")
	private String productType;

	/**
	 * 仅banner挂件起作用；商品排序号，序号越小越优先
	 */
	@ApiField("sort_no")
	private Long sortNo;

	public String getDisplayScene() {
		return this.displayScene;
	}
	public void setDisplayScene(String displayScene) {
		this.displayScene = displayScene;
	}

	public String getProductId() {
		return this.productId;
	}
	public void setProductId(String productId) {
		this.productId = productId;
	}

	public String getProductType() {
		return this.productType;
	}
	public void setProductType(String productType) {
		this.productType = productType;
	}

	public Long getSortNo() {
		return this.sortNo;
	}
	public void setSortNo(Long sortNo) {
		this.sortNo = sortNo;
	}

}
