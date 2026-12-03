package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 千问眼镜蚂小财订阅列表查询接口
 *
 * @author auto create
 * @since 1.0, 2026-11-11 10:58:00
 */
public class AlipayFinanceFundSubscribeQueryModel extends AlipayObject {

	private static final long serialVersionUID = 7484235486935575428L;

	/**
	 * 查询股票、基金编码
	 */
	@ApiField("code")
	private String code;

	/**
	 * QWEN_GLASSES
	 */
	@ApiField("device_channel")
	private String deviceChannel;

	/**
	 * 设备编码
	 */
	@ApiField("device_sn")
	private String deviceSn;

	/**
	 * 用户支付宝openid
	 */
	@ApiField("open_id")
	private String openId;

	/**
	 * 查询股票、基金类型
	 */
	@ApiField("type")
	private String type;

	/**
	 * 用户支付宝2088uid
	 */
	@ApiField("user_id")
	private String userId;

	public String getCode() {
		return this.code;
	}
	public void setCode(String code) {
		this.code = code;
	}

	public String getDeviceChannel() {
		return this.deviceChannel;
	}
	public void setDeviceChannel(String deviceChannel) {
		this.deviceChannel = deviceChannel;
	}

	public String getDeviceSn() {
		return this.deviceSn;
	}
	public void setDeviceSn(String deviceSn) {
		this.deviceSn = deviceSn;
	}

	public String getOpenId() {
		return this.openId;
	}
	public void setOpenId(String openId) {
		this.openId = openId;
	}

	public String getType() {
		return this.type;
	}
	public void setType(String type) {
		this.type = type;
	}

	public String getUserId() {
		return this.userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}

}
