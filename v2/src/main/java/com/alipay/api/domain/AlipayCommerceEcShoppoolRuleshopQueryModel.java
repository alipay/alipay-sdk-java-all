package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 按费控使用规则查询企业码门店
 *
 * @author auto create
 * @since 1.0, 2026-12-17 14:23:52
 */
public class AlipayCommerceEcShoppoolRuleshopQueryModel extends AlipayObject {

	private static final long serialVersionUID = 5473797939513464455L;

	/**
	 * 按门店所在省或市筛选。`province_id` 和 city_id 至少填一个，两个都填时须同时匹配。
	 */
	@ApiField("address_info")
	private AdressInfo addressInfo;

	/**
	 * 要查询的企业码企业 ID。接口用它校验调用方是否有权访问目标企业，并校验费控使用规则是否属于该企业。
	 */
	@ApiField("enterprise_id")
	private String enterpriseId;

	/**
	 * 查询以指定经纬度为中心、半径范围内的门店。传入围栏时，经度、纬度和半径均必填。`radius` 单位为公里，支持小数，须大于 0 且不超过 100。
	 */
	@ApiField("fence_info")
	private FenceInfo fenceInfo;

	/**
	 * 按支付宝经营类目编码筛选。传入多组类目时，匹配任意一组即可。省略此参数时，按费控规则圈选结果继续查询。
	 */
	@ApiListField("mcc_list")
	@ApiField("ec_mcc_info")
	private List<EcMccInfo> mccList;

	/**
	 * 在费控规则圈选范围内，按门店名称或别名搜索。省略时跳过名称筛选。
	 */
	@ApiField("shop_name")
	private String shopName;

	/**
	 * 目标企业的费控使用规则 ID。接口按该规则圈选可用门店，再应用调用方传入的筛选条件。
	 */
	@ApiField("standard_id")
	private String standardId;

	/**
	 * 按门店关联的支付宝收单 PID 筛选。传入多个 PID 时，匹配任意一个即可，结果仍须满足费控规则和其他查询条件。省略或传空数组时，跳过此筛选。
	 */
	@ApiListField("trade_pid_list")
	@ApiField("string")
	private List<String> tradePidList;

	public AdressInfo getAddressInfo() {
		return this.addressInfo;
	}
	public void setAddressInfo(AdressInfo addressInfo) {
		this.addressInfo = addressInfo;
	}

	public String getEnterpriseId() {
		return this.enterpriseId;
	}
	public void setEnterpriseId(String enterpriseId) {
		this.enterpriseId = enterpriseId;
	}

	public FenceInfo getFenceInfo() {
		return this.fenceInfo;
	}
	public void setFenceInfo(FenceInfo fenceInfo) {
		this.fenceInfo = fenceInfo;
	}

	public List<EcMccInfo> getMccList() {
		return this.mccList;
	}
	public void setMccList(List<EcMccInfo> mccList) {
		this.mccList = mccList;
	}

	public String getShopName() {
		return this.shopName;
	}
	public void setShopName(String shopName) {
		this.shopName = shopName;
	}

	public String getStandardId() {
		return this.standardId;
	}
	public void setStandardId(String standardId) {
		this.standardId = standardId;
	}

	public List<String> getTradePidList() {
		return this.tradePidList;
	}
	public void setTradePidList(List<String> tradePidList) {
		this.tradePidList = tradePidList;
	}

}
