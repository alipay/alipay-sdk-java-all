package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 社会风险明细
 *
 * @author auto create
 * @since 1.0, 2026-11-16 13:58:01
 */
public class SocialRiskInfo extends AlipayObject {

	private static final long serialVersionUID = 4695271646449284821L;

	/**
	 * 是否涉案
	 */
	@ApiField("has_cases")
	private Boolean hasCases;

	/**
	 * 风险描述原始文本
	 */
	@ApiField("risk_desc")
	private String riskDesc;

	/**
	 * 风险检测明细项
	 */
	@ApiField("risk_detail")
	private SocialRiskDetail riskDetail;

	public Boolean getHasCases() {
		return this.hasCases;
	}
	public void setHasCases(Boolean hasCases) {
		this.hasCases = hasCases;
	}

	public String getRiskDesc() {
		return this.riskDesc;
	}
	public void setRiskDesc(String riskDesc) {
		this.riskDesc = riskDesc;
	}

	public SocialRiskDetail getRiskDetail() {
		return this.riskDetail;
	}
	public void setRiskDetail(SocialRiskDetail riskDetail) {
		this.riskDetail = riskDetail;
	}

}
