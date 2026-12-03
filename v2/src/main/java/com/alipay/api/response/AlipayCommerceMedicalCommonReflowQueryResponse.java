package com.alipay.api.response;

import java.util.Date;
import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.medical.common.reflow.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-06 18:22:59
 */
public class AlipayCommerceMedicalCommonReflowQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 8147675429348225862L;

	/** 
	 * 返现时间
	 */
	@ApiField("award_time")
	private Date awardTime;

	/** 
	 * 是否已有返现记录
	 */
	@ApiField("has_cashback")
	private Boolean hasCashback;

	public void setAwardTime(Date awardTime) {
		this.awardTime = awardTime;
	}
	public Date getAwardTime( ) {
		return this.awardTime;
	}

	public void setHasCashback(Boolean hasCashback) {
		this.hasCashback = hasCashback;
	}
	public Boolean getHasCashback( ) {
		return this.hasCashback;
	}

}
