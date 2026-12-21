package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.ExchangeInfo;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.exchange.bind.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-07 17:08:00
 */
public class AlipayCommerceExchangeBindQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 4379529256251357539L;

	/** 
	 * null
	 */
	@ApiListField("exchange_list")
	@ApiField("exchange_info")
	private List<ExchangeInfo> exchangeList;

	public void setExchangeList(List<ExchangeInfo> exchangeList) {
		this.exchangeList = exchangeList;
	}
	public List<ExchangeInfo> getExchangeList( ) {
		return this.exchangeList;
	}

}
