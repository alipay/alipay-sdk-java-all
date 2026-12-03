package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 支付交易号查询
 *
 * @author auto create
 * @since 1.0, 2026-11-20 18:44:53
 */
public class AlipayCommerceMedicalRegisterPaytradenoQueryModel extends AlipayObject {

	private static final long serialVersionUID = 3662782279472929747L;

	/**
	 * 业务渠道编码，由调用方按挂号渠道接入配置传入；未配置时不传。
	 */
	@ApiField("channel")
	private String channel;

	/**
	 * 货币类型（CNY/USD/EUR等） 默认：CNY 人民币
	 */
	@ApiField("currency")
	private String currency;

	/**
	 * 服务商编码，由服务商接入配置提供，用于定位对应的挂号服务商。
	 */
	@ApiField("isv_code")
	private String isvCode;

	/**
	 * 随机字符串
	 */
	@ApiField("nonce_str")
	private String nonceStr;

	/**
	 * 支付宝用户在当前应用下的OpenID，由调用方通过支付宝用户授权获取；网关映射为内部user_id
	 */
	@ApiField("open_id")
	private String openId;

	/**
	 * 服务商侧挂号订单标识，从服务商创建订单的返回结果获取。
	 */
	@ApiField("out_order_id")
	private String outOrderId;

	/**
	 * 扩展入参
	 */
	@ApiField("pay_prop")
	private String payProp;

	/**
	 * 支付类型，枚举值 0：线下支付 1： 医保支付 2：自费支付 3.支持线下&医保支付 4.支持线下&自费支付 5.支持医保&自费支付 6.支持线下&医保支付&自费支付 7.支持线上支付宝方式支付 8.支持线上医保支付 9.支持线上 wx 方式支付 交易唤起支付接口。
	 */
	@ApiField("pay_type")
	private String payType;

	/**
	 * 平台编码，由服务商接入配置提供，与服务商约定的挂号平台保持一致。
	 */
	@ApiField("platform_code")
	private String platformCode;

	/**
	 * 业务场景编码，由调用方按挂号场景接入配置传入；未配置时不传。
	 */
	@ApiField("scene_code")
	private String sceneCode;

	/**
	 * 业务请求时间戳，对应原代码timestamp字段；timestamp为网关保留参数，平台使用biz_timestamp，后端接入时需增加字段别名映射。
	 */
	@ApiField("time_stamp")
	private String timeStamp;

	/**
	 * 支付宝用户UID；与open_id至少传一个，网关将open_id转换为user_id。
	 */
	@ApiField("user_id")
	private String userId;

	public String getChannel() {
		return this.channel;
	}
	public void setChannel(String channel) {
		this.channel = channel;
	}

	public String getCurrency() {
		return this.currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public String getIsvCode() {
		return this.isvCode;
	}
	public void setIsvCode(String isvCode) {
		this.isvCode = isvCode;
	}

	public String getNonceStr() {
		return this.nonceStr;
	}
	public void setNonceStr(String nonceStr) {
		this.nonceStr = nonceStr;
	}

	public String getOpenId() {
		return this.openId;
	}
	public void setOpenId(String openId) {
		this.openId = openId;
	}

	public String getOutOrderId() {
		return this.outOrderId;
	}
	public void setOutOrderId(String outOrderId) {
		this.outOrderId = outOrderId;
	}

	public String getPayProp() {
		return this.payProp;
	}
	public void setPayProp(String payProp) {
		this.payProp = payProp;
	}

	public String getPayType() {
		return this.payType;
	}
	public void setPayType(String payType) {
		this.payType = payType;
	}

	public String getPlatformCode() {
		return this.platformCode;
	}
	public void setPlatformCode(String platformCode) {
		this.platformCode = platformCode;
	}

	public String getSceneCode() {
		return this.sceneCode;
	}
	public void setSceneCode(String sceneCode) {
		this.sceneCode = sceneCode;
	}

	public String getTimeStamp() {
		return this.timeStamp;
	}
	public void setTimeStamp(String timeStamp) {
		this.timeStamp = timeStamp;
	}

	public String getUserId() {
		return this.userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}

}
