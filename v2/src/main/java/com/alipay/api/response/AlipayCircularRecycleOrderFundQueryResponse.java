package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.RecycleFundFlowInfo;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.circular.recycle.order.fund.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-24 10:33:03
 */
public class AlipayCircularRecycleOrderFundQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 2682537534118645812L;

	/** 
	 * null
	 */
	@ApiListField("fund_records")
	@ApiField("recycle_fund_flow_info")
	private List<RecycleFundFlowInfo> fundRecords;

	/** 
	 * 回收商订单号
	 */
	@ApiField("merchant_order_no")
	private String merchantOrderNo;

	/** 
	 * 交易订单id
	 */
	@ApiField("order_id")
	private String orderId;

	/** 
	 * 支付的类型
	 */
	@ApiField("payment_type")
	private String paymentType;

	public void setFundRecords(List<RecycleFundFlowInfo> fundRecords) {
		this.fundRecords = fundRecords;
	}
	public List<RecycleFundFlowInfo> getFundRecords( ) {
		return this.fundRecords;
	}

	public void setMerchantOrderNo(String merchantOrderNo) {
		this.merchantOrderNo = merchantOrderNo;
	}
	public String getMerchantOrderNo( ) {
		return this.merchantOrderNo;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}
	public String getOrderId( ) {
		return this.orderId;
	}

	public void setPaymentType(String paymentType) {
		this.paymentType = paymentType;
	}
	public String getPaymentType( ) {
		return this.paymentType;
	}

}
