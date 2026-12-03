package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 按舆情平台租户预警查询
 *
 * @author auto create
 * @since 1.0, 2026-11-12 09:53:01
 */
public class GrandsecurityBizrisksOpinionAlarmQueryModel extends AlipayObject {

	private static final long serialVersionUID = 5343894534844823553L;

	/**
	 * 具体项目参数
	 */
	@ApiField("alarm_query")
	private Object alarmQuery;

	/**
	 * 结束时间，用于时间范围取值
	 */
	@ApiField("end_time_str")
	private String endTimeStr;

	/**
	 * 排序方式
	 */
	@ApiField("order_bykey")
	private String orderBykey;

	/**
	 * 请求id
	 */
	@ApiField("request_id")
	private String requestId;

	/**
	 * 开始时间，用于时间范围取值
	 */
	@ApiField("start_time_str")
	private String startTimeStr;

	/**
	 * 舆情平台对应生成的对外开放的团队hashId
	 */
	@ApiField("teamhash_id")
	private String teamhashId;

	public Object getAlarmQuery() {
		return this.alarmQuery;
	}
	public void setAlarmQuery(Object alarmQuery) {
		this.alarmQuery = alarmQuery;
	}

	public String getEndTimeStr() {
		return this.endTimeStr;
	}
	public void setEndTimeStr(String endTimeStr) {
		this.endTimeStr = endTimeStr;
	}

	public String getOrderBykey() {
		return this.orderBykey;
	}
	public void setOrderBykey(String orderBykey) {
		this.orderBykey = orderBykey;
	}

	public String getRequestId() {
		return this.requestId;
	}
	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}

	public String getStartTimeStr() {
		return this.startTimeStr;
	}
	public void setStartTimeStr(String startTimeStr) {
		this.startTimeStr = startTimeStr;
	}

	public String getTeamhashId() {
		return this.teamhashId;
	}
	public void setTeamhashId(String teamhashId) {
		this.teamhashId = teamhashId;
	}

}
