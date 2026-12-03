package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.ins.scene.order.change.consult response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-18 11:10:17
 */
public class AlipayInsSceneOrderChangeConsultResponse extends AlipayResponse {

	private static final long serialVersionUID = 4165984469373588893L;

	/** 
	 * 收费类型
	 */
	@ApiField("charge_type")
	private String chargeType;

	/** 
	 * 咨询单号
	 */
	@ApiField("consult_order_id")
	private String consultOrderId;

	/** 
	 * 批改费用（单位：分）
	 */
	@ApiField("endorse_price")
	private Long endorsePrice;

	public void setChargeType(String chargeType) {
		this.chargeType = chargeType;
	}
	public String getChargeType( ) {
		return this.chargeType;
	}

	public void setConsultOrderId(String consultOrderId) {
		this.consultOrderId = consultOrderId;
	}
	public String getConsultOrderId( ) {
		return this.consultOrderId;
	}

	public void setEndorsePrice(Long endorsePrice) {
		this.endorsePrice = endorsePrice;
	}
	public Long getEndorsePrice( ) {
		return this.endorsePrice;
	}

}
