package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.PointStoreShop;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.operation.mallhome.pointstoreshop.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-11 13:55:33
 */
public class AlipayCommerceOperationMallhomePointstoreshopQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 7727149534251445331L;

	/** 
	 * null
	 */
	@ApiListField("items")
	@ApiField("point_store_shop")
	private List<PointStoreShop> items;

	/** 
	 * 当前页码。
	 */
	@ApiField("page_no")
	private Long pageNo;

	/** 
	 * 当前分页大小。
	 */
	@ApiField("page_size")
	private Long pageSize;

	/** 
	 * 当前请求授权范围内的匹配门店总条数。
	 */
	@ApiField("total")
	private Long total;

	public void setItems(List<PointStoreShop> items) {
		this.items = items;
	}
	public List<PointStoreShop> getItems( ) {
		return this.items;
	}

	public void setPageNo(Long pageNo) {
		this.pageNo = pageNo;
	}
	public Long getPageNo( ) {
		return this.pageNo;
	}

	public void setPageSize(Long pageSize) {
		this.pageSize = pageSize;
	}
	public Long getPageSize( ) {
		return this.pageSize;
	}

	public void setTotal(Long total) {
		this.total = total;
	}
	public Long getTotal( ) {
		return this.total;
	}

}
