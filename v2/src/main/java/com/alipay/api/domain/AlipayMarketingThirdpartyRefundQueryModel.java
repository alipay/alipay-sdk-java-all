package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 三方码退款异常订单查询
 *
 * @author auto create
 * @since 1.0, 2026-11-23 16:17:58
 */
public class AlipayMarketingThirdpartyRefundQueryModel extends AlipayObject {

	private static final long serialVersionUID = 3434559517515515359L;

	/**
	 * 退款异常订单的结束时间，可选，格式 yyyy-MM-dd HH:mm:ss
	 */
	@ApiField("end_time")
	private String endTime;

	/**
	 * 页码，从 1 开始
	 */
	@ApiField("page_num")
	private Long pageNum;

	/**
	 * 每页条数,最大限制100
	 */
	@ApiField("page_size")
	private Long pageSize;

	/**
	 * 退款异常订单的开始时间，可选，格式 yyyy-MM-dd HH:mm:ss
	 */
	@ApiField("start_time")
	private String startTime;

	public String getEndTime() {
		return this.endTime;
	}
	public void setEndTime(String endTime) {
		this.endTime = endTime;
	}

	public Long getPageNum() {
		return this.pageNum;
	}
	public void setPageNum(Long pageNum) {
		this.pageNum = pageNum;
	}

	public Long getPageSize() {
		return this.pageSize;
	}
	public void setPageSize(Long pageSize) {
		this.pageSize = pageSize;
	}

	public String getStartTime() {
		return this.startTime;
	}
	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}

}
