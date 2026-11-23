package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 发货评估方案
 *
 * @author auto create
 * @since 1.0, 2026-11-07 09:32:56
 */
public class ShipAssessmentRes extends AlipayObject {

	private static final long serialVersionUID = 2834353149857867258L;

	/**
	 * 商户自定义的因子，创建定制发货评估方案时选择的商户自有因子
	 */
	@ApiField("custom_factors")
	private String customFactors;

	/**
	 * 在租安盾发货评估后台获取
	 */
	@ApiField("risk_scheme_id")
	private String riskSchemeId;

	public String getCustomFactors() {
		return this.customFactors;
	}
	public void setCustomFactors(String customFactors) {
		this.customFactors = customFactors;
	}

	public String getRiskSchemeId() {
		return this.riskSchemeId;
	}
	public void setRiskSchemeId(String riskSchemeId) {
		this.riskSchemeId = riskSchemeId;
	}

}
