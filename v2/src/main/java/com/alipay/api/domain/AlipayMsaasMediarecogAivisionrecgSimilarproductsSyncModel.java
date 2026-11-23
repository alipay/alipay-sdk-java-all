package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 服务商向支付宝同步相似品对接口
 *
 * @author auto create
 * @since 1.0, 2026-11-13 10:23:03
 */
public class AlipayMsaasMediarecogAivisionrecgSimilarproductsSyncModel extends AlipayObject {

	private static final long serialVersionUID = 2357877895655546993L;

	/**
	 * 服务商ID
	 */
	@ApiField("isv_id")
	private String isvId;

	/**
	 * 商户ID
	 */
	@ApiField("merchant_id")
	private String merchantId;

	/**
	 * 可下载的 JSON 文件 URL，服务端通过 HTTP GET 下载并解析
	 */
	@ApiField("similar_goods_group_file_url")
	private String similarGoodsGroupFileUrl;

	public String getIsvId() {
		return this.isvId;
	}
	public void setIsvId(String isvId) {
		this.isvId = isvId;
	}

	public String getMerchantId() {
		return this.merchantId;
	}
	public void setMerchantId(String merchantId) {
		this.merchantId = merchantId;
	}

	public String getSimilarGoodsGroupFileUrl() {
		return this.similarGoodsGroupFileUrl;
	}
	public void setSimilarGoodsGroupFileUrl(String similarGoodsGroupFileUrl) {
		this.similarGoodsGroupFileUrl = similarGoodsGroupFileUrl;
	}

}
