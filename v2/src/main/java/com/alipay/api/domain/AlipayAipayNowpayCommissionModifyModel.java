package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 存量商品抽佣修改
 *
 * @author auto create
 * @since 1.0, 2026-11-24 21:32:59
 */
public class AlipayAipayNowpayCommissionModifyModel extends AlipayObject {

	private static final long serialVersionUID = 2517727885673877276L;

	/**
	 * 商品是否开启抽佣
	 */
	@ApiField("commission_enabled")
	private Boolean commissionEnabled;

	/**
	 * 商品所有者标识
	 */
	@ApiField("external_owner_id")
	private String externalOwnerId;

	/**
	 * 商品/应用标识
	 */
	@ApiField("out_product_id")
	private String outProductId;

	public Boolean getCommissionEnabled() {
		return this.commissionEnabled;
	}
	public void setCommissionEnabled(Boolean commissionEnabled) {
		this.commissionEnabled = commissionEnabled;
	}

	public String getExternalOwnerId() {
		return this.externalOwnerId;
	}
	public void setExternalOwnerId(String externalOwnerId) {
		this.externalOwnerId = externalOwnerId;
	}

	public String getOutProductId() {
		return this.outProductId;
	}
	public void setOutProductId(String outProductId) {
		this.outProductId = outProductId;
	}

}
