package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.domain.AiPayConsultTemplate;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.aipay.payment.preconsult response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-17 15:17:58
 */
public class AlipayAipayPaymentPreconsultResponse extends AlipayResponse {

	private static final long serialVersionUID = 3568259988833799652L;

	/** 
	 * 业务数据
	 */
	@ApiField("business_data")
	private String businessData;

	/** 
	 * 组件模板
	 */
	@ApiField("template")
	private AiPayConsultTemplate template;

	public void setBusinessData(String businessData) {
		this.businessData = businessData;
	}
	public String getBusinessData( ) {
		return this.businessData;
	}

	public void setTemplate(AiPayConsultTemplate template) {
		this.template = template;
	}
	public AiPayConsultTemplate getTemplate( ) {
		return this.template;
	}

}
