package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 分众返现活动商品同步
 *
 * @author auto create
 * @since 1.0, 2026-11-06 16:56:06
 */
public class AlipayCommerceRetailCashbackproductSyncModel extends AlipayObject {

	private static final long serialVersionUID = 5738539991325983848L;

	/**
	 * 操作类型，支持CREATE、UPDATE
	 */
	@ApiField("operate_type")
	private String operateType;

	/**
	 * 商品信息
	 */
	@ApiField("product")
	private String product;

	public String getOperateType() {
		return this.operateType;
	}
	public void setOperateType(String operateType) {
		this.operateType = operateType;
	}

	public String getProduct() {
		return this.product;
	}
	public void setProduct(String product) {
		this.product = product;
	}

}
