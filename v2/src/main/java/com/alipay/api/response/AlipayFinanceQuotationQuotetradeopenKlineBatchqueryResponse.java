package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.QuotationKLineDTO;
import com.alipay.api.domain.KLineFailureOpenApiDTO;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.finance.quotation.quotetradeopen.kline.batchquery response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-05 10:53:01
 */
public class AlipayFinanceQuotationQuotetradeopenKlineBatchqueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 2384145568721448867L;

	/** 
	 * null
	 */
	@ApiListField("data")
	@ApiField("quotation_k_line_d_t_o")
	private List<QuotationKLineDTO> data;

	/** 
	 * null
	 */
	@ApiListField("failures")
	@ApiField("k_line_failure_open_api_d_t_o")
	private List<KLineFailureOpenApiDTO> failures;

	public void setData(List<QuotationKLineDTO> data) {
		this.data = data;
	}
	public List<QuotationKLineDTO> getData( ) {
		return this.data;
	}

	public void setFailures(List<KLineFailureOpenApiDTO> failures) {
		this.failures = failures;
	}
	public List<KLineFailureOpenApiDTO> getFailures( ) {
		return this.failures;
	}

}
