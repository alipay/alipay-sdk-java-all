package com.alipay.api.domain;

import java.util.Date;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * mac回流数据
 *
 * @author auto create
 * @since 1.0, 2026-11-06 18:22:59
 */
public class AlipayCommerceMedicalCommonReflowCreateormodifyModel extends AlipayObject {

	private static final long serialVersionUID = 3533641745187954151L;

	/**
	 * 69码（明细 barcode，取命中订单明细条码）
	 */
	@ApiField("bar_code")
	private String barCode;

	/**
	 * 渠道（shop_name；如需店铺编码 shop_no 另加字段）
	 */
	@ApiField("channel")
	private String channel;

	/**
	 * 发货完成时间
	 */
	@ApiField("consign_time")
	private Date consignTime;

	/**
	 * mac_id（sn_list 口径）
	 */
	@ApiField("mac_id")
	private String macId;

	/**
	 * 订单创建时间（trade_time）
	 */
	@ApiField("order_create_time")
	private Date orderCreateTime;

	/**
	 * 订单号（明细 src_tid
	 */
	@ApiField("order_id")
	private String orderId;

	/**
	 * 订单状态
	 */
	@ApiField("order_status")
	private String orderStatus;

	/**
	 * 订单类型
	 */
	@ApiField("order_type")
	private String orderType;

	/**
	 * 拼接字段
	 */
	@ApiField("param_info")
	private String paramInfo;

	/**
	 * 订单支付时间
	 */
	@ApiField("pay_time")
	private Date payTime;

	/**
	 * 订单退款时间
	 */
	@ApiField("refund_time")
	private Date refundTime;

	public String getBarCode() {
		return this.barCode;
	}
	public void setBarCode(String barCode) {
		this.barCode = barCode;
	}

	public String getChannel() {
		return this.channel;
	}
	public void setChannel(String channel) {
		this.channel = channel;
	}

	public Date getConsignTime() {
		return this.consignTime;
	}
	public void setConsignTime(Date consignTime) {
		this.consignTime = consignTime;
	}

	public String getMacId() {
		return this.macId;
	}
	public void setMacId(String macId) {
		this.macId = macId;
	}

	public Date getOrderCreateTime() {
		return this.orderCreateTime;
	}
	public void setOrderCreateTime(Date orderCreateTime) {
		this.orderCreateTime = orderCreateTime;
	}

	public String getOrderId() {
		return this.orderId;
	}
	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public String getOrderStatus() {
		return this.orderStatus;
	}
	public void setOrderStatus(String orderStatus) {
		this.orderStatus = orderStatus;
	}

	public String getOrderType() {
		return this.orderType;
	}
	public void setOrderType(String orderType) {
		this.orderType = orderType;
	}

	public String getParamInfo() {
		return this.paramInfo;
	}
	public void setParamInfo(String paramInfo) {
		this.paramInfo = paramInfo;
	}

	public Date getPayTime() {
		return this.payTime;
	}
	public void setPayTime(Date payTime) {
		this.payTime = payTime;
	}

	public Date getRefundTime() {
		return this.refundTime;
	}
	public void setRefundTime(Date refundTime) {
		this.refundTime = refundTime;
	}

}
