package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: zhima.customer.growth.taskaward.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-13 14:34:31
 */
public class ZhimaCustomerGrowthTaskawardQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 2267297117379366746L;

	/** 
	 * 固定为AWARD_ADDITION。
	 */
	@ApiField("award_type")
	private String awardType;

	/** 
	 * 预期增加的成长值，单位为成长值；数值取任务配置AwardValue.growthValue，已盖帽返回0；不是人民币金额。
	 */
	@ApiField("award_value")
	private Long awardValue;

	public void setAwardType(String awardType) {
		this.awardType = awardType;
	}
	public String getAwardType( ) {
		return this.awardType;
	}

	public void setAwardValue(Long awardValue) {
		this.awardValue = awardValue;
	}
	public Long getAwardValue( ) {
		return this.awardValue;
	}

}
