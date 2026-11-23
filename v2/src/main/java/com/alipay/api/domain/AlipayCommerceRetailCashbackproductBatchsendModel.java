package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 分众返现活动投放计划商品关系批量同步
 *
 * @author auto create
 * @since 1.0, 2026-11-06 17:02:59
 */
public class AlipayCommerceRetailCashbackproductBatchsendModel extends AlipayObject {

	private static final long serialVersionUID = 4153597399761382143L;

	/**
	 * 操作类型
	 */
	@ApiField("operate_type")
	private String operateType;

	/**
	 * null
	 */
	@ApiListField("products")
	@ApiField("string")
	private List<String> products;

	public String getOperateType() {
		return this.operateType;
	}
	public void setOperateType(String operateType) {
		this.operateType = operateType;
	}

	public List<String> getProducts() {
		return this.products;
	}
	public void setProducts(List<String> products) {
		this.products = products;
	}

}
