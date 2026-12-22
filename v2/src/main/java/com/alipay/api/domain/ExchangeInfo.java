package com.alipay.api.domain;

import java.util.Date;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-12-07 17:08:00
 */
public class ExchangeInfo extends AlipayObject {

	private static final long serialVersionUID = 1144127652496449381L;

	/**
	 * ALIPAY + 18 位数字
	 */
	@ApiField("exchange_code")
	private String exchangeCode;

	/**
	 * 兑换品状态
	 */
	@ApiField("exchange_status")
	private String exchangeStatus;

	/**
	 * 下单时的兑换品商品名称
	 */
	@ApiField("item_name")
	private String itemName;

	/**
	 * 售卖订单ID
	 */
	@ApiField("order_id")
	private String orderId;

	/**
	 * 门店ID
	 */
	@ApiField("shop_id")
	private String shopId;

	/**
	 * 到期时间
	 */
	@ApiField("valid_end_time")
	private Date validEndTime;

	/**
	 * 生效开始时间
	 */
	@ApiField("valid_start_time")
	private Date validStartTime;

	public String getExchangeCode() {
		return this.exchangeCode;
	}
	public void setExchangeCode(String exchangeCode) {
		this.exchangeCode = exchangeCode;
	}

	public String getExchangeStatus() {
		return this.exchangeStatus;
	}
	public void setExchangeStatus(String exchangeStatus) {
		this.exchangeStatus = exchangeStatus;
	}

	public String getItemName() {
		return this.itemName;
	}
	public void setItemName(String itemName) {
		this.itemName = itemName;
	}

	public String getOrderId() {
		return this.orderId;
	}
	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public String getShopId() {
		return this.shopId;
	}
	public void setShopId(String shopId) {
		this.shopId = shopId;
	}

	public Date getValidEndTime() {
		return this.validEndTime;
	}
	public void setValidEndTime(Date validEndTime) {
		this.validEndTime = validEndTime;
	}

	public Date getValidStartTime() {
		return this.validStartTime;
	}
	public void setValidStartTime(Date validStartTime) {
		this.validStartTime = validStartTime;
	}

}
