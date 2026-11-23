package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 云值店门店AI状态设置为AI服务升级模式
 *
 * @author auto create
 * @since 1.0, 2026-11-05 20:18:00
 */
public class AlipayMsaasMediarecogAivisionstoredShopUpgradeModel extends AlipayObject {

	private static final long serialVersionUID = 3257257245984389241L;

	/**
	 * 2088开头的账号id
	 */
	@ApiField("isv_pid")
	private String isvPid;

	/**
	 * 门店名
	 */
	@ApiField("shop_name")
	private String shopName;

	/**
	 * 门店唯一id
	 */
	@ApiField("shop_pid")
	private String shopPid;

	public String getIsvPid() {
		return this.isvPid;
	}
	public void setIsvPid(String isvPid) {
		this.isvPid = isvPid;
	}

	public String getShopName() {
		return this.shopName;
	}
	public void setShopName(String shopName) {
		this.shopName = shopName;
	}

	public String getShopPid() {
		return this.shopPid;
	}
	public void setShopPid(String shopPid) {
		this.shopPid = shopPid;
	}

}
