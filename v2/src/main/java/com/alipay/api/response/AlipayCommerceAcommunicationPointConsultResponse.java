package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.TopUpPointAssetInfo;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.acommunication.point.consult response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-12 15:02:01
 */
public class AlipayCommerceAcommunicationPointConsultResponse extends AlipayResponse {

	private static final long serialVersionUID = 6278325167746356854L;

	/** 
	 * null
	 */
	@ApiListField("asset_consult_infos")
	@ApiField("top_up_point_asset_info")
	private List<TopUpPointAssetInfo> assetConsultInfos;

	public void setAssetConsultInfos(List<TopUpPointAssetInfo> assetConsultInfos) {
		this.assetConsultInfos = assetConsultInfos;
	}
	public List<TopUpPointAssetInfo> getAssetConsultInfos( ) {
		return this.assetConsultInfos;
	}

}
