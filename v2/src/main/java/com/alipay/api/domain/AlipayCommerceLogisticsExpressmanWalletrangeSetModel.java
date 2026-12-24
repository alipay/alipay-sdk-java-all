package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 快递员钱包余额梯度阈值配置
 *
 * @author auto create
 * @since 1.0, 2026-12-09 14:59:35
 */
public class AlipayCommerceLogisticsExpressmanWalletrangeSetModel extends AlipayObject {

	private static final long serialVersionUID = 2885469123557829882L;

	/**
	 * 钱包域合作商户编码，须与调用方商户主体一致
	 */
	@ApiField("brand_code")
	private String brandCode;

	/**
	 * 余额充足阈值金额（单位：分）
	 */
	@ApiField("high_threshold")
	private String highThreshold;

	/**
	 * 余额不足阈值金额（单位：分）
	 */
	@ApiField("low_threshold")
	private String lowThreshold;

	/**
	 * 传入且存在驿站级配置时用驿站级阈值；为空表示设置商户级阈值
	 */
	@ApiField("station_id")
	private String stationId;

	public String getBrandCode() {
		return this.brandCode;
	}
	public void setBrandCode(String brandCode) {
		this.brandCode = brandCode;
	}

	public String getHighThreshold() {
		return this.highThreshold;
	}
	public void setHighThreshold(String highThreshold) {
		this.highThreshold = highThreshold;
	}

	public String getLowThreshold() {
		return this.lowThreshold;
	}
	public void setLowThreshold(String lowThreshold) {
		this.lowThreshold = lowThreshold;
	}

	public String getStationId() {
		return this.stationId;
	}
	public void setStationId(String stationId) {
		this.stationId = stationId;
	}

}
