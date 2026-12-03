package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.SymbolAttachDTO;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.finance.quotation.quotetradeopen.symbolattach.batchquery response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-30 19:57:58
 */
public class AlipayFinanceQuotationQuotetradeopenSymbolattachBatchqueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 6889123124631494889L;

	/** 
	 * null
	 */
	@ApiListField("data")
	@ApiField("symbol_attach_d_t_o")
	private List<SymbolAttachDTO> data;

	public void setData(List<SymbolAttachDTO> data) {
		this.data = data;
	}
	public List<SymbolAttachDTO> getData( ) {
		return this.data;
	}

}
