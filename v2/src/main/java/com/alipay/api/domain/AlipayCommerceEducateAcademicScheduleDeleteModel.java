package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 周期排课删除
 *
 * @author auto create
 * @since 1.0, 2026-12-07 13:03:03
 */
public class AlipayCommerceEducateAcademicScheduleDeleteModel extends AlipayObject {

	private static final long serialVersionUID = 7364564941114628496L;

	/**
	 * 学校ID
	 */
	@ApiField("inst_id")
	private String instId;

	/**
	 * 幂等ID
	 */
	@ApiField("request_id")
	private String requestId;

	/**
	 * 排课ID
	 */
	@ApiField("schedule_id")
	private String scheduleId;

	public String getInstId() {
		return this.instId;
	}
	public void setInstId(String instId) {
		this.instId = instId;
	}

	public String getRequestId() {
		return this.requestId;
	}
	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}

	public String getScheduleId() {
		return this.scheduleId;
	}
	public void setScheduleId(String scheduleId) {
		this.scheduleId = scheduleId;
	}

}
