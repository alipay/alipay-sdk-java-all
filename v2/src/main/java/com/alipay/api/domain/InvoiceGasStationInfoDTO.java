package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 成品油加油站特定要素明细
 *
 * @author auto create
 * @since 1.0, 2026-11-03 14:55:11
 */
public class InvoiceGasStationInfoDTO extends AlipayObject {

	private static final long serialVersionUID = 7451813436364277584L;

	/**
	 * 支付渠道
	 */
	@ApiField("channel_type")
	private String channelType;

	/**
	 * 加油枪号
	 */
	@ApiField("gas_gun_no")
	private String gasGunNo;

	/**
	 * 加油油站的名称
	 */
	@ApiField("gas_station_name")
	private String gasStationName;

	/**
	 * 加油油站的税号
	 */
	@ApiField("gas_station_tax_no")
	private String gasStationTaxNo;

	/**
	 * 开票触发方式
	 */
	@ApiField("invoice_trigger_type")
	private String invoiceTriggerType;

	/**
	 * 不含税总额，单位元
	 */
	@ApiField("item_amount")
	private String itemAmount;

	/**
	 * 商品数量
	 */
	@ApiField("item_num")
	private String itemNum;

	/**
	 * 开票订单状态
	 */
	@ApiField("order_status")
	private String orderStatus;

	/**
	 * 支付时间
	 */
	@ApiField("pay_time")
	private String payTime;

	/**
	 * 加油车辆车牌号
	 */
	@ApiField("plate_no")
	private String plateNo;

	/**
	 * 对应的商品明细序号
	 */
	@ApiField("related_item_serial_no")
	private Long relatedItemSerialNo;

	/**
	 * 成品油明细序号
	 */
	@ApiField("serial_no")
	private Long serialNo;

	/**
	 * 交易流水号（商户订单号）
	 */
	@ApiField("trade_biz_no")
	private String tradeBizNo;

	/**
	 * 交易（支付）单号
	 */
	@ApiField("trade_no")
	private String tradeNo;

	/**
	 * 交易产品
	 */
	@ApiField("trade_product")
	private String tradeProduct;

	/**
	 * 不含税单价，单位元
	 */
	@ApiField("unit_price")
	private String unitPrice;

	public String getChannelType() {
		return this.channelType;
	}
	public void setChannelType(String channelType) {
		this.channelType = channelType;
	}

	public String getGasGunNo() {
		return this.gasGunNo;
	}
	public void setGasGunNo(String gasGunNo) {
		this.gasGunNo = gasGunNo;
	}

	public String getGasStationName() {
		return this.gasStationName;
	}
	public void setGasStationName(String gasStationName) {
		this.gasStationName = gasStationName;
	}

	public String getGasStationTaxNo() {
		return this.gasStationTaxNo;
	}
	public void setGasStationTaxNo(String gasStationTaxNo) {
		this.gasStationTaxNo = gasStationTaxNo;
	}

	public String getInvoiceTriggerType() {
		return this.invoiceTriggerType;
	}
	public void setInvoiceTriggerType(String invoiceTriggerType) {
		this.invoiceTriggerType = invoiceTriggerType;
	}

	public String getItemAmount() {
		return this.itemAmount;
	}
	public void setItemAmount(String itemAmount) {
		this.itemAmount = itemAmount;
	}

	public String getItemNum() {
		return this.itemNum;
	}
	public void setItemNum(String itemNum) {
		this.itemNum = itemNum;
	}

	public String getOrderStatus() {
		return this.orderStatus;
	}
	public void setOrderStatus(String orderStatus) {
		this.orderStatus = orderStatus;
	}

	public String getPayTime() {
		return this.payTime;
	}
	public void setPayTime(String payTime) {
		this.payTime = payTime;
	}

	public String getPlateNo() {
		return this.plateNo;
	}
	public void setPlateNo(String plateNo) {
		this.plateNo = plateNo;
	}

	public Long getRelatedItemSerialNo() {
		return this.relatedItemSerialNo;
	}
	public void setRelatedItemSerialNo(Long relatedItemSerialNo) {
		this.relatedItemSerialNo = relatedItemSerialNo;
	}

	public Long getSerialNo() {
		return this.serialNo;
	}
	public void setSerialNo(Long serialNo) {
		this.serialNo = serialNo;
	}

	public String getTradeBizNo() {
		return this.tradeBizNo;
	}
	public void setTradeBizNo(String tradeBizNo) {
		this.tradeBizNo = tradeBizNo;
	}

	public String getTradeNo() {
		return this.tradeNo;
	}
	public void setTradeNo(String tradeNo) {
		this.tradeNo = tradeNo;
	}

	public String getTradeProduct() {
		return this.tradeProduct;
	}
	public void setTradeProduct(String tradeProduct) {
		this.tradeProduct = tradeProduct;
	}

	public String getUnitPrice() {
		return this.unitPrice;
	}
	public void setUnitPrice(String unitPrice) {
		this.unitPrice = unitPrice;
	}

}
