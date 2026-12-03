package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 云值守订单关闭
 *
 * @author auto create
 * @since 1.0, 2026-11-23 19:57:58
 */
public class AlipayMsaasMediarecogAivisionstoredOrderCloseModel extends AlipayObject {

	private static final long serialVersionUID = 2698385443661717259L;

	/**
	 * isv pid
	 */
	@ApiField("isv_pid")
	private String isvPid;

	/**
	 * 订单id
	 */
	@ApiField("order_id")
	private String orderId;

	/**
	 * 门店pid
	 */
	@ApiField("shop_pid")
	private String shopPid;

	public String getIsvPid() {
		return this.isvPid;
	}
	public void setIsvPid(String isvPid) {
		this.isvPid = isvPid;
	}

	public String getOrderId() {
		return this.orderId;
	}
	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public String getShopPid() {
		return this.shopPid;
	}
	public void setShopPid(String shopPid) {
		this.shopPid = shopPid;
	}

}
