package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 分众返现活动投放计划商品关系同步
 *
 * @author auto create
 * @since 1.0, 2026-11-24 16:53:01
 */
public class AlipayCommerceRetailCashbackrelationSyncModel extends AlipayObject {

	private static final long serialVersionUID = 8324629285927791365L;

	/**
	 * 批次ID
	 */
	@ApiField("batch_id")
	private String batchId;

	/**
	 * 投放计划ID
	 */
	@ApiField("delivery_plan_id")
	private String deliveryPlanId;

	/**
	 * 添加或移除
	 */
	@ApiField("operate_type")
	private String operateType;

	/**
	 * null
	 */
	@ApiListField("product_relation_list")
	@ApiField("product_relation_d_t_o")
	private List<ProductRelationDTO> productRelationList;

	public String getBatchId() {
		return this.batchId;
	}
	public void setBatchId(String batchId) {
		this.batchId = batchId;
	}

	public String getDeliveryPlanId() {
		return this.deliveryPlanId;
	}
	public void setDeliveryPlanId(String deliveryPlanId) {
		this.deliveryPlanId = deliveryPlanId;
	}

	public String getOperateType() {
		return this.operateType;
	}
	public void setOperateType(String operateType) {
		this.operateType = operateType;
	}

	public List<ProductRelationDTO> getProductRelationList() {
		return this.productRelationList;
	}
	public void setProductRelationList(List<ProductRelationDTO> productRelationList) {
		this.productRelationList = productRelationList;
	}

}
