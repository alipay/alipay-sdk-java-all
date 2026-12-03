package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 用于批量查询证券产品认购码信息
 *
 * @author auto create
 * @since 1.0, 2026-11-30 19:57:58
 */
public class AlipayFinanceQuotationQuotetradeopenSymbolattachBatchqueryModel extends AlipayObject {

	private static final long serialVersionUID = 1321665362295423723L;

	/**
	 * null
	 */
	@ApiListField("symbols")
	@ApiField("string")
	private List<String> symbols;

	public List<String> getSymbols() {
		return this.symbols;
	}
	public void setSymbols(List<String> symbols) {
		this.symbols = symbols;
	}

}
