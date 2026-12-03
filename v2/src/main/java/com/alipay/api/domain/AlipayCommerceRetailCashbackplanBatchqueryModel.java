package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 分众返现活动投放计划列表查询
 *
 * @author auto create
 * @since 1.0, 2026-11-06 16:56:31
 */
public class AlipayCommerceRetailCashbackplanBatchqueryModel extends AlipayObject {

	private static final long serialVersionUID = 3745911168519856944L;

	/**
	 * FEEDS展示
	 */
	@ApiField("delivery_form")
	private String deliveryForm;

	/**
	 * 页码（页）
	 */
	@ApiField("page_no")
	private Long pageNo;

	/**
	 * 页大小（条）
	 */
	@ApiField("page_size")
	private Long pageSize;

	/**
	 * 查询条件
	 */
	@ApiField("search_config")
	private String searchConfig;

	public String getDeliveryForm() {
		return this.deliveryForm;
	}
	public void setDeliveryForm(String deliveryForm) {
		this.deliveryForm = deliveryForm;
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

	public String getSearchConfig() {
		return this.searchConfig;
	}
	public void setSearchConfig(String searchConfig) {
		this.searchConfig = searchConfig;
	}

}
