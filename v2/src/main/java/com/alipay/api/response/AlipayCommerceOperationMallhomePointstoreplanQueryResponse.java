package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.PointStorePlan;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.operation.mallhome.pointstoreplan.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-11 13:58:01
 */
public class AlipayCommerceOperationMallhomePointstoreplanQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 6761182663548974789L;

	/** 
	 * null
	 */
	@ApiListField("items")
	@ApiField("point_store_plan")
	private List<PointStorePlan> items;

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
	 * 仅当前授权商场交集内的匹配计划总条数。
	 */
	@ApiField("total")
	private Long total;

	public void setItems(List<PointStorePlan> items) {
		this.items = items;
	}
	public List<PointStorePlan> getItems( ) {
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
