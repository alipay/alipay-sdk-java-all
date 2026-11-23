package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: zhima.customer.growth.order.notify response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-13 14:38:02
 */
public class ZhimaCustomerGrowthOrderNotifyResponse extends AlipayResponse {

	private static final long serialVersionUID = 3634487189774258816L;

	/** 
	 * 订单业务处理结论：PROCESSED表示本次订单已按规则处理；IGNORED_UNAUTHORIZED表示未授权而忽略，不写购买事实不发奖；ALREADY_PROCESSED表示订单先前已处理，本次幂等忽略。该字段不表示接口调用异常，接口异常采用平台标准错误响应。
	 */
	@ApiField("process_status")
	private String processStatus;

	public void setProcessStatus(String processStatus) {
		this.processStatus = processStatus;
	}
	public String getProcessStatus( ) {
		return this.processStatus;
	}

}
