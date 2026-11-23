package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 就诊卡查询
 *
 * @author auto create
 * @since 1.0, 2026-11-20 18:44:52
 */
public class AlipayCommerceMedicalRegisterMedicalcardQueryModel extends AlipayObject {

	private static final long serialVersionUID = 2793456871272115516L;

	/**
	 * 业务渠道编码，由调用方按挂号渠道接入配置传入；未配置时不传。
	 */
	@ApiField("channel")
	private String channel;

	/**
	 * 服务商侧医院标识，从服务商医院基础数据或当前选中医院信息获取，非支付宝医院标准编码。
	 */
	@ApiField("hospital_id")
	private String hospitalId;

	/**
	 * 服务商编码，由服务商接入配置提供，用于定位对应的挂号服务商。
	 */
	@ApiField("isv_code")
	private String isvCode;

	/**
	 * 支付宝用户在当前应用下的OpenID，由调用方通过支付宝用户授权获取；网关映射为内部user_id
	 */
	@ApiField("open_id")
	private String openId;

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

	public String getHospitalId() {
		return this.hospitalId;
	}
	public void setHospitalId(String hospitalId) {
		this.hospitalId = hospitalId;
	}

	public String getIsvCode() {
		return this.isvCode;
	}
	public void setIsvCode(String isvCode) {
		this.isvCode = isvCode;
	}

	public String getOpenId() {
		return this.openId;
	}
	public void setOpenId(String openId) {
		this.openId = openId;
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
