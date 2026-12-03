package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 订单发货物流单号信息
 *
 * @author auto create
 * @since 1.0, 2026-11-23 14:39:37
 */
public class OrderLogisticsInfoOpenApiVO extends AlipayObject {

	private static final long serialVersionUID = 8184524496595659115L;

	/**
	 * 新物流公司编码
	 */
	@ApiField("delivery_id")
	private String deliveryId;

	/**
	 * 新运单号
	 */
	@ApiField("waybill_id")
	private String waybillId;

	public String getDeliveryId() {
		return this.deliveryId;
	}
	public void setDeliveryId(String deliveryId) {
		this.deliveryId = deliveryId;
	}

	public String getWaybillId() {
		return this.waybillId;
	}
	public void setWaybillId(String waybillId) {
		this.waybillId = waybillId;
	}

}
