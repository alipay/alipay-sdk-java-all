package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 分众商城运营类目字典分页查询
 *
 * @author auto create
 * @since 1.0, 2026-12-09 17:03:02
 */
public class AlipayCommerceRetailCashbackcategoryBatchqueryModel extends AlipayObject {

	private static final long serialVersionUID = 1563623979868718469L;

	/**
	 * 页码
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
	@ApiField("search")
	private String search;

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

	public String getSearch() {
		return this.search;
	}
	public void setSearch(String search) {
		this.search = search;
	}

}
