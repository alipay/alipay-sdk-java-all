package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 商品信息
 *
 * @author auto create
 * @since 1.0, 2026-11-12 17:04:37
 */
public class SampleItemInfoDTO extends AlipayObject {

	private static final long serialVersionUID = 5159511192573556651L;

	/**
	 * 外部商户的商品编码（对应商品接口中的sku_code），外部商户的商品唯一标识
	 */
	@ApiField("sku_code")
	private String skuCode;

	public String getSkuCode() {
		return this.skuCode;
	}
	public void setSkuCode(String skuCode) {
		this.skuCode = skuCode;
	}

}
