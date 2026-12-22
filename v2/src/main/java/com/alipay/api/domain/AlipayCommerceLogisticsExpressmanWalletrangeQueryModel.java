package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 快递员钱包余额档位查询
 *
 * @author auto create
 * @since 1.0, 2026-12-09 15:02:59
 */
public class AlipayCommerceLogisticsExpressmanWalletrangeQueryModel extends AlipayObject {

	private static final long serialVersionUID = 6678723156934496988L;

	/**
	 * 钱包域合作商户编码
	 */
	@ApiField("brand_code")
	private String brandCode;

	/**
	 * 用户openId
	 */
	@ApiField("open_id")
	private String openId;

	/**
	 * 如果该值不为空，会用驿站ID查询
	 */
	@ApiField("station_id")
	private String stationId;

	/**
	 * 用户userId
	 */
	@ApiField("user_id")
	private String userId;

	public String getBrandCode() {
		return this.brandCode;
	}
	public void setBrandCode(String brandCode) {
		this.brandCode = brandCode;
	}

	public String getOpenId() {
		return this.openId;
	}
	public void setOpenId(String openId) {
		this.openId = openId;
	}

	public String getStationId() {
		return this.stationId;
	}
	public void setStationId(String stationId) {
		this.stationId = stationId;
	}

	public String getUserId() {
		return this.userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}

}
