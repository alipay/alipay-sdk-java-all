package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: datadigital.anttech.weather.historyforecast.submit response.
 * 
 * @author auto create
 * @since 1.0, 2026-10-28 20:17:55
 */
public class DatadigitalAnttechWeatherHistoryforecastSubmitResponse extends AlipayResponse {

	private static final long serialVersionUID = 5519147718199843767L;

	/** 
	 * 受理成功后原样返回客户请求ID。此时不等待数据读取或文件生成，请使用该ID调用结果查询接口。
	 */
	@ApiField("request_id")
	private String requestId;

	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}
	public String getRequestId( ) {
		return this.requestId;
	}

}
