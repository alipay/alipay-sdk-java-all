package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.TransportServiceRecommendItem;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.transport.service.recommend response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-03 11:38:00
 */
public class AlipayCommerceTransportServiceRecommendResponse extends AlipayResponse {

	private static final long serialVersionUID = 5185267999672339419L;

	/** 
	 * 原样返回商户请求号
	 */
	@ApiField("out_request_no")
	private String outRequestNo;

	/** 
	 * 请求链路ID，便于问题排查
	 */
	@ApiField("request_trace_id")
	private String requestTraceId;

	/** 
	 * 可推荐的服务列表
	 */
	@ApiListField("service_list")
	@ApiField("transport_service_recommend_item")
	private List<TransportServiceRecommendItem> serviceList;

	public void setOutRequestNo(String outRequestNo) {
		this.outRequestNo = outRequestNo;
	}
	public String getOutRequestNo( ) {
		return this.outRequestNo;
	}

	public void setRequestTraceId(String requestTraceId) {
		this.requestTraceId = requestTraceId;
	}
	public String getRequestTraceId( ) {
		return this.requestTraceId;
	}

	public void setServiceList(List<TransportServiceRecommendItem> serviceList) {
		this.serviceList = serviceList;
	}
	public List<TransportServiceRecommendItem> getServiceList( ) {
		return this.serviceList;
	}

}
