package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 分众返现活动投放计划商品关系分页查询
 *
 * @author auto create
 * @since 1.0, 2026-11-06 16:56:26
 */
public class AlipayCommerceRetailCashbackrelationBatchqueryModel extends AlipayObject {

	private static final long serialVersionUID = 1431725629535913978L;

	/**
	 * 投放计划ID
	 */
	@ApiField("delivery_plan_id")
	private String deliveryPlanId;

	/**
	 * 页码
	 */
	@ApiField("page_no")
	private Long pageNo;

	/**
	 * 页大小(条)
	 */
	@ApiField("page_size")
	private Long pageSize;

	public String getDeliveryPlanId() {
		return this.deliveryPlanId;
	}
	public void setDeliveryPlanId(String deliveryPlanId) {
		this.deliveryPlanId = deliveryPlanId;
	}

	public Long getPageNo() {
		return this.pageNo;
	}
	public void setPageNo(Long pageNo) {
		this.pageNo = pageNo;
	}

	public Long getPageSize() {
		return this.pageSize;
	}
	public void setPageSize(Long pageSize) {
		this.pageSize = pageSize;
	}

}
