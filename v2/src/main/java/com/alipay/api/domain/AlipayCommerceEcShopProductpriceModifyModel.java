package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 门店商品单价批量维护
 *
 * @author auto create
 * @since 1.0, 2026-11-12 15:52:56
 */
public class AlipayCommerceEcShopProductpriceModifyModel extends AlipayObject {

	private static final long serialVersionUID = 8148485361857738786L;

	/**
	 * 商家企业 ID，用于商家自调用时进行企业鉴权 当前字段已废弃(该字段已经不再适用该场景，切换到了商家PID)
	 */
	@ApiField("merchant_enterprise_id")
	@Deprecated
	private String merchantEnterpriseId;

	/**
	 * 商家支付宝 PID，用于商家自调用时进行企业鉴权
	 */
	@ApiField("merchant_pid")
	private String merchantPid;

	/**
	 * 服务商 ID，用于标识代商家调用的服务商。
	 */
	@ApiField("service_provider_id")
	private String serviceProviderId;

	/**
	 * null
	 */
	@ApiListField("shop_product_price_list")
	@ApiField("shop_product_price_list")
	private List<ShopProductPriceList> shopProductPriceList;

	public String getMerchantEnterpriseId() {
		return this.merchantEnterpriseId;
	}
	public void setMerchantEnterpriseId(String merchantEnterpriseId) {
		this.merchantEnterpriseId = merchantEnterpriseId;
	}

	public String getMerchantPid() {
		return this.merchantPid;
	}
	public void setMerchantPid(String merchantPid) {
		this.merchantPid = merchantPid;
	}

	public String getServiceProviderId() {
		return this.serviceProviderId;
	}
	public void setServiceProviderId(String serviceProviderId) {
		this.serviceProviderId = serviceProviderId;
	}

	public List<ShopProductPriceList> getShopProductPriceList() {
		return this.shopProductPriceList;
	}
	public void setShopProductPriceList(List<ShopProductPriceList> shopProductPriceList) {
		this.shopProductPriceList = shopProductPriceList;
	}

}
