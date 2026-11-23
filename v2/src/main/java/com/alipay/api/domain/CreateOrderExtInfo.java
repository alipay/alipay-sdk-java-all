package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 创单扩展字段
 *
 * @author auto create
 * @since 1.0, 2026-11-16 17:32:58
 */
public class CreateOrderExtInfo extends AlipayObject {

	private static final long serialVersionUID = 2211293526386971493L;

	/**
	 * 硬件设备检测场景需要在创单时传入阿福应用id
	 */
	@ApiField("afu_app_id")
	private String afuAppId;

	public String getAfuAppId() {
		return this.afuAppId;
	}
	public void setAfuAppId(String afuAppId) {
		this.afuAppId = afuAppId;
	}

}
