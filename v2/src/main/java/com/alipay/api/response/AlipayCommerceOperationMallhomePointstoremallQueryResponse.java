package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.PointStoreMall;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.operation.mallhome.pointstoremall.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-11 13:55:34
 */
public class AlipayCommerceOperationMallhomePointstoremallQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 7685742793271249959L;

	/** 
	 * null
	 */
	@ApiListField("items")
	@ApiField("point_store_mall")
	private List<PointStoreMall> items;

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
	 * 当前请求授权范围内的匹配商场总条数。
	 */
	@ApiField("total")
	private Long total;

	public void setItems(List<PointStoreMall> items) {
		this.items = items;
	}
	public List<PointStoreMall> getItems( ) {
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
