package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.CashbackDeliveryPlanVO;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.retail.cashbackplan.batchquery response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-06 16:56:31
 */
public class AlipayCommerceRetailCashbackplanBatchqueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 6875973754434881164L;

	/** 
	 * null
	 */
	@ApiListField("delivery_plan_list")
	@ApiField("cashback_delivery_plan_v_o")
	private List<CashbackDeliveryPlanVO> deliveryPlanList;

	/** 
	 * 总数据量（条）
	 */
	@ApiField("total_num")
	private Long totalNum;

	public void setDeliveryPlanList(List<CashbackDeliveryPlanVO> deliveryPlanList) {
		this.deliveryPlanList = deliveryPlanList;
	}
	public List<CashbackDeliveryPlanVO> getDeliveryPlanList( ) {
		return this.deliveryPlanList;
	}

	public void setTotalNum(Long totalNum) {
		this.totalNum = totalNum;
	}
	public Long getTotalNum( ) {
		return this.totalNum;
	}

}
