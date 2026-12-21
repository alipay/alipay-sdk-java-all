package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 直连模式查询收费能力和档位
 *
 * @author auto create
 * @since 1.0, 2026-12-18 14:54:59
 */
public class AlipayAipayNowpaydirectChargeQueryModel extends AlipayObject {

	private static final long serialVersionUID = 6375573893212134757L;

	/**
	 * 外部商品id，从管理小程序商品详情页获取
	 */
	@ApiField("out_product_id")
	private String outProductId;

	public String getOutProductId() {
		return this.outProductId;
	}
	public void setOutProductId(String outProductId) {
		this.outProductId = outProductId;
	}

}
