package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 分众返现商城搜索关键词同步
 *
 * @author auto create
 * @since 1.0, 2026-12-09 17:00:32
 */
public class AlipayCommerceRetailCashbacksearchkeySyncModel extends AlipayObject {

	private static final long serialVersionUID = 4175244471287169538L;

	/**
	 * null
	 */
	@ApiListField("keywords")
	@ApiField("string")
	private List<String> keywords;

	public List<String> getKeywords() {
		return this.keywords;
	}
	public void setKeywords(List<String> keywords) {
		this.keywords = keywords;
	}

}
