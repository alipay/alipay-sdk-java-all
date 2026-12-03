package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.career.jobinterview.initialize response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-23 15:28:01
 */
public class AlipayCommerceCareerJobinterviewInitializeResponse extends AlipayResponse {

	private static final long serialVersionUID = 3395889495758572667L;

	/** 
	 * 面试邀约到期时间
	 */
	@ApiField("interview_expire_time")
	private String interviewExpireTime;

	/** 
	 * 候选人面试的专属链接，长链接。
	 */
	@ApiField("interview_url")
	private String interviewUrl;

	/** 
	 * 平台生成的面试订单号；同一业务流水重复邀约返回同一个订单号。
	 */
	@ApiField("order_no")
	private String orderNo;

	/** 
	 * 平台面试订单号，由AI面试系统生成，与out_biz_no一对一关联。
	 */
	@ApiField("out_biz_no")
	private String outBizNo;

	/** 
	 * 候选人面试的专属链接，短链接。
	 */
	@ApiField("shorten_url")
	private String shortenUrl;

	/** 
	 * 首次邀约成功为 REGISTERED。
	 */
	@ApiField("status")
	private String status;

	public void setInterviewExpireTime(String interviewExpireTime) {
		this.interviewExpireTime = interviewExpireTime;
	}
	public String getInterviewExpireTime( ) {
		return this.interviewExpireTime;
	}

	public void setInterviewUrl(String interviewUrl) {
		this.interviewUrl = interviewUrl;
	}
	public String getInterviewUrl( ) {
		return this.interviewUrl;
	}

	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}
	public String getOrderNo( ) {
		return this.orderNo;
	}

	public void setOutBizNo(String outBizNo) {
		this.outBizNo = outBizNo;
	}
	public String getOutBizNo( ) {
		return this.outBizNo;
	}

	public void setShortenUrl(String shortenUrl) {
		this.shortenUrl = shortenUrl;
	}
	public String getShortenUrl( ) {
		return this.shortenUrl;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	public String getStatus( ) {
		return this.status;
	}

}
