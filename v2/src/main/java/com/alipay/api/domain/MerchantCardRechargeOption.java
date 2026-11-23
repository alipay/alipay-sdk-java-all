package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 续充档位
 *
 * @author auto create
 * @since 1.0, 2026-11-06 15:40:20
 */
public class MerchantCardRechargeOption extends AlipayObject {

	private static final long serialVersionUID = 7825584396584474678L;

	/**
	 * 续充原价，单位分。根据续充售价+主售价和主原价等比例计算出该续充原价。
	 */
	@ApiField("recharge_origin_price")
	private Long rechargeOriginPrice;

	/**
	 * 续充售价，单位分。
	 */
	@ApiField("recharge_sale_price")
	private Long rechargeSalePrice;

	public Long getRechargeOriginPrice() {
		return this.rechargeOriginPrice;
	}
	public void setRechargeOriginPrice(Long rechargeOriginPrice) {
		this.rechargeOriginPrice = rechargeOriginPrice;
	}

	public Long getRechargeSalePrice() {
		return this.rechargeSalePrice;
	}
	public void setRechargeSalePrice(Long rechargeSalePrice) {
		this.rechargeSalePrice = rechargeSalePrice;
	}

}
