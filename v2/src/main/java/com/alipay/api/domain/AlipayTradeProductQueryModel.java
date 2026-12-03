package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 商品查询
 *
 * @author auto create
 * @since 1.0, 2026-12-01 14:13:04
 */
public class AlipayTradeProductQueryModel extends AlipayObject {

	private static final long serialVersionUID = 2848794132248458554L;

	/**
	 * 商品id，通过创建接口获取
	 */
	@ApiField("product_id")
	private String productId;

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

	public String getProductId() {
		return this.productId;
	}
	public void setProductId(String productId) {
		this.productId = productId;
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
