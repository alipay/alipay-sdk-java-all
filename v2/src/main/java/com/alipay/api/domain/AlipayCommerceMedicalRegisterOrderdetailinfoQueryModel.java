package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 挂号订单详情查询
 *
 * @author auto create
 * @since 1.0, 2026-11-20 18:44:51
 */
public class AlipayCommerceMedicalRegisterOrderdetailinfoQueryModel extends AlipayObject {

	private static final long serialVersionUID = 6456189998711938375L;

	/**
	 * 业务渠道编码，由调用方按挂号渠道接入配置传入；未配置时不传。
	 */
	@ApiField("channel")
	private String channel;

	/**
	 * 服务商编码，由服务商接入配置提供，用于定位对应的挂号服务商。
	 */
	@ApiField("isv_code")
	private String isvCode;

	/**
	 * 是否需要国际化，对应原代码needI18n；平台字段名按数字字母分隔规则使用need_i_18_n。
	 */
	@ApiField("need_i_18_n")
	private Boolean needI18N;

	/**
	 * 支付宝用户在当前应用下的OpenID，由调用方通过支付宝用户授权获取；网关映射为内部user_id
	 */
	@ApiField("open_id")
	private String openId;

	/**
	 * 域内挂号订单标识，从创建挂号订单的返回结果获取。
	 */
	@ApiField("order_id")
	private String orderId;

	/**
	 * 数据来源，数据侧根据订单来源分析用户订单，不参与业务逻辑，直接透传 "orderProp":{ "chatId":"123123123", "扩展字段":"123" }
	 */
	@ApiField("order_prop")
	private String orderProp;

	/**
	 * 服务商侧挂号订单标识，从服务商创建订单的返回结果获取。
	 */
	@ApiField("out_order_id")
	private String outOrderId;

	/**
	 * 域内就诊人标识，从已有就诊人查询或创建结果获取。
	 */
	@ApiField("patient_id")
	private String patientId;

	/**
	 * 平台编码，由服务商接入配置提供，与服务商约定的挂号平台保持一致。
	 */
	@ApiField("platform_code")
	private String platformCode;

	/**
	 * 可不传，默认从域内订单存储读取订单；传01时主动查询服务商并同步订单状态。
	 */
	@ApiField("query_type")
	private String queryType;

	/**
	 * 业务场景编码，由调用方按挂号场景接入配置传入；未配置时不传。
	 */
	@ApiField("scene_code")
	private String sceneCode;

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

	public String getIsvCode() {
		return this.isvCode;
	}
	public void setIsvCode(String isvCode) {
		this.isvCode = isvCode;
	}

	public Boolean getNeedI18N() {
		return this.needI18N;
	}
	public void setNeedI18N(Boolean needI18N) {
		this.needI18N = needI18N;
	}

	public String getOpenId() {
		return this.openId;
	}
	public void setOpenId(String openId) {
		this.openId = openId;
	}

	public String getOrderId() {
		return this.orderId;
	}
	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public String getOrderProp() {
		return this.orderProp;
	}
	public void setOrderProp(String orderProp) {
		this.orderProp = orderProp;
	}

	public String getOutOrderId() {
		return this.outOrderId;
	}
	public void setOutOrderId(String outOrderId) {
		this.outOrderId = outOrderId;
	}

	public String getPatientId() {
		return this.patientId;
	}
	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}

	public String getPlatformCode() {
		return this.platformCode;
	}
	public void setPlatformCode(String platformCode) {
		this.platformCode = platformCode;
	}

	public String getQueryType() {
		return this.queryType;
	}
	public void setQueryType(String queryType) {
		this.queryType = queryType;
	}

	public String getSceneCode() {
		return this.sceneCode;
	}
	public void setSceneCode(String sceneCode) {
		this.sceneCode = sceneCode;
	}

	public String getUserId() {
		return this.userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}

}
