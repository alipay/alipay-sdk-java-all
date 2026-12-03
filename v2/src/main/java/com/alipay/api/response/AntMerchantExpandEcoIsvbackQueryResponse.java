package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.domain.AssetEcoOrderIsvBackDetail;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: ant.merchant.expand.eco.isvback.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-30 15:02:58
 */
public class AntMerchantExpandEcoIsvbackQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 5789968421857389598L;

	/** 
	 * 订单明细行列表
	 */
	@ApiField("eco_order_isv_back_details")
	private AssetEcoOrderIsvBackDetail ecoOrderIsvBackDetails;

	/** 
	 * 是否有下一页
	 */
	@ApiField("has_next_page")
	private Boolean hasNextPage;

	public void setEcoOrderIsvBackDetails(AssetEcoOrderIsvBackDetail ecoOrderIsvBackDetails) {
		this.ecoOrderIsvBackDetails = ecoOrderIsvBackDetails;
	}
	public AssetEcoOrderIsvBackDetail getEcoOrderIsvBackDetails( ) {
		return this.ecoOrderIsvBackDetails;
	}

	public void setHasNextPage(Boolean hasNextPage) {
		this.hasNextPage = hasNextPage;
	}
	public Boolean getHasNextPage( ) {
		return this.hasNextPage;
	}

}
