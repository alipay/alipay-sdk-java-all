package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 碳普惠用户出行行为查询
 *
 * @author auto create
 * @since 1.0, 2026-11-11 20:32:58
 */
public class AlipayCommerceCarboninclusionGreenbehaviorQueryModel extends AlipayObject {

	private static final long serialVersionUID = 4577952119674773438L;

	/**
	 * 查询时间终点(包含); 需要传yyyy-MM-dd HH:mm:ss格式时间
	 */
	@ApiField("end_time")
	private String endTime;

	/**
	 * 分页大小
	 */
	@ApiField("page_size")
	private Long pageSize;

	/**
	 * 分页游标. 首次查询可以为空
	 */
	@ApiField("page_token")
	private String pageToken;

	/**
	 * 幂等ID长度必须在1到64之间
	 */
	@ApiField("request_id")
	private String requestId;

	/**
	 * 查询时间起点(包含); 需要传yyyy-MM-dd HH:mm:ss格式时间
	 */
	@ApiField("start_time")
	private String startTime;

	/**
	 * 用户ID; 业务系统自定的用户标识
	 */
	@ApiField("user_code")
	private String userCode;

	public String getEndTime() {
		return this.endTime;
	}
	public void setEndTime(String endTime) {
		this.endTime = endTime;
	}

	public Long getPageSize() {
		return this.pageSize;
	}
	public void setPageSize(Long pageSize) {
		this.pageSize = pageSize;
	}

	public String getPageToken() {
		return this.pageToken;
	}
	public void setPageToken(String pageToken) {
		this.pageToken = pageToken;
	}

	public String getRequestId() {
		return this.requestId;
	}
	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}

	public String getStartTime() {
		return this.startTime;
	}
	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}

	public String getUserCode() {
		return this.userCode;
	}
	public void setUserCode(String userCode) {
		this.userCode = userCode;
	}

}
