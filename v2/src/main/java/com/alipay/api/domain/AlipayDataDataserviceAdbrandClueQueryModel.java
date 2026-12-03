package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 品牌馆留资信息查询
 *
 * @author auto create
 * @since 1.0, 2026-11-25 16:38:03
 */
public class AlipayDataDataserviceAdbrandClueQueryModel extends AlipayObject {

	private static final long serialVersionUID = 3867752334362819765L;

	/**
	 * 业务token
	 */
	@ApiField("biz_token")
	private String bizToken;

	/**
	 * 留资结束日期
	 */
	@ApiField("end_date")
	private String endDate;

	/**
	 * 页面id，运营线下同步客户
	 */
	@ApiField("page_id")
	private String pageId;

	/**
	 * 页数
	 */
	@ApiField("page_no")
	private Long pageNo;

	/**
	 * 页大小，单位：条
	 */
	@ApiField("page_size")
	private Long pageSize;

	/**
	 * 留资开始日期
	 */
	@ApiField("start_date")
	private String startDate;

	public String getBizToken() {
		return this.bizToken;
	}
	public void setBizToken(String bizToken) {
		this.bizToken = bizToken;
	}

	public String getEndDate() {
		return this.endDate;
	}
	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

	public String getPageId() {
		return this.pageId;
	}
	public void setPageId(String pageId) {
		this.pageId = pageId;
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

	public String getStartDate() {
		return this.startDate;
	}
	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}

}
