package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 价格查询
 *
 * @author auto create
 * @since 1.0, 2026-12-01 14:13:04
 */
public class AlipayTradePriceQueryModel extends AlipayObject {

	private static final long serialVersionUID = 4585373996865213564L;

	/**
	 * 价格id
	 */
	@ApiField("price_id")
	private String priceId;

	/**
	 * null
	 */
	@ApiListField("query_options")
	@ApiField("string")
	private List<String> queryOptions;

	/**
	 * 二级商户ID
	 */
	@ApiField("smid")
	private String smid;

	public String getPriceId() {
		return this.priceId;
	}
	public void setPriceId(String priceId) {
		this.priceId = priceId;
	}

	public List<String> getQueryOptions() {
		return this.queryOptions;
	}
	public void setQueryOptions(List<String> queryOptions) {
		this.queryOptions = queryOptions;
	}

	public String getSmid() {
		return this.smid;
	}
	public void setSmid(String smid) {
		this.smid = smid;
	}

}
