package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 查询购买结果
 *
 * @author auto create
 * @since 1.0, 2026-11-09 10:27:58
 */
public class AlipayAipayNowpayPurchaseQueryModel extends AlipayObject {

	private static final long serialVersionUID = 4831294169538665469L;

	/**
	 * 平台买家标识
	 */
	@ApiField("external_buyer_id")
	private String externalBuyerId;

	/**
	 * 平台商品所有者标识
	 */
	@ApiField("external_owner_id")
	private String externalOwnerId;

	/**
	 * 外部商品标识
	 */
	@ApiField("out_product_id")
	private String outProductId;

	/**
	 * purchase.create 创建购买链接时传入的请求幂等号。额度包场景尽量传，否则超过半小时订单无法查询结果
	 */
	@ApiField("out_request_no")
	private String outRequestNo;

	/**
	 * purchase.create/consult 响应中的购买链接标识。
	 */
	@ApiField("purchase_link_id")
	private String purchaseLinkId;

	/**
	 * purchase.create 创建购买链接时若有指定档位需传
	 */
	@ApiField("sku_id")
	private String skuId;

	public String getExternalBuyerId() {
		return this.externalBuyerId;
	}
	public void setExternalBuyerId(String externalBuyerId) {
		this.externalBuyerId = externalBuyerId;
	}

	public String getExternalOwnerId() {
		return this.externalOwnerId;
	}
	public void setExternalOwnerId(String externalOwnerId) {
		this.externalOwnerId = externalOwnerId;
	}

	public String getOutProductId() {
		return this.outProductId;
	}
	public void setOutProductId(String outProductId) {
		this.outProductId = outProductId;
	}

	public String getOutRequestNo() {
		return this.outRequestNo;
	}
	public void setOutRequestNo(String outRequestNo) {
		this.outRequestNo = outRequestNo;
	}

	public String getPurchaseLinkId() {
		return this.purchaseLinkId;
	}
	public void setPurchaseLinkId(String purchaseLinkId) {
		this.purchaseLinkId = purchaseLinkId;
	}

	public String getSkuId() {
		return this.skuId;
	}
	public void setSkuId(String skuId) {
		this.skuId = skuId;
	}

}
