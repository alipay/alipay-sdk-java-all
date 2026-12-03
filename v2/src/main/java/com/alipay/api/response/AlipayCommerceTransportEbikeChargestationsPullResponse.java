package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.EbikeChargeStation;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.transport.ebike.chargestations.pull response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-26 15:27:59
 */
public class AlipayCommerceTransportEbikeChargestationsPullResponse extends AlipayResponse {

	private static final long serialVersionUID = 3422612121894238321L;

	/** 
	 * null
	 */
	@ApiListField("ebike_charge_station_list")
	@ApiField("ebike_charge_station")
	private List<EbikeChargeStation> ebikeChargeStationList;

	/** 
	 * 下一页的游标；调用方需要消费该字段作为下一页查询的「上一页返回的游标」入参
	 */
	@ApiField("next_cursor")
	private String nextCursor;

	/** 
	 * 当前页码
	 */
	@ApiField("page_no")
	private Long pageNo;

	/** 
	 * 分页大小
	 */
	@ApiField("page_size")
	private Long pageSize;

	/** 
	 * 分页查询数据总条数，根据总条数进行分页滑动chu
	 */
	@ApiField("total")
	private Long total;

	public void setEbikeChargeStationList(List<EbikeChargeStation> ebikeChargeStationList) {
		this.ebikeChargeStationList = ebikeChargeStationList;
	}
	public List<EbikeChargeStation> getEbikeChargeStationList( ) {
		return this.ebikeChargeStationList;
	}

	public void setNextCursor(String nextCursor) {
		this.nextCursor = nextCursor;
	}
	public String getNextCursor( ) {
		return this.nextCursor;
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
