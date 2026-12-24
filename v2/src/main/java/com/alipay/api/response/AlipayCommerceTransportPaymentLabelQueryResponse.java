package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.LabelHitDTO;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.transport.payment.label.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-24 15:33:54
 */
public class AlipayCommerceTransportPaymentLabelQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 3436263521885735161L;

	/** 
	 * 是否命中该标签。true=命中;对 LOW_PAYMENT 即为低支付力人群;false=未命中(含查无标签/空 value/fail-safe 异常兜底)
	 */
	@ApiField("is_hit")
	private Boolean isHit;

	/** 
	 * null
	 */
	@ApiListField("label_results")
	@ApiField("label_hit_d_t_o")
	private List<LabelHitDTO> labelResults;

	public void setIsHit(Boolean isHit) {
		this.isHit = isHit;
	}
	public Boolean getIsHit( ) {
		return this.isHit;
	}

	public void setLabelResults(List<LabelHitDTO> labelResults) {
		this.labelResults = labelResults;
	}
	public List<LabelHitDTO> getLabelResults( ) {
		return this.labelResults;
	}

}
