package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 就诊卡查询
 *
 * @author auto create
 * @since 1.0, 2026-12-02 10:01:26
 */
public class AlipayCommerceMedicalRegisterMedicalcardQueryModel extends AlipayObject {

	private static final long serialVersionUID = 5152968155887472792L;

	/**
	 *   │ 参数说明 │ 就诊人证件号码（明文）。须与 patient_name、card_type 整组传入，单独或拆散传入不生效。
	 */
	@ApiField("card_no")
	private String cardNo;

	/**
	 * 证件类型枚举码，须与 patient_name、card_no 整组传入。
	 */
	@ApiField("card_type")
	private String cardType;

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
	 * 就诊人姓名。与 card_no、card_type 组成三要素
	 */
	@ApiField("patient_name")
	private String patientName;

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

	public String getCardNo() {
		return this.cardNo;
	}
	public void setCardNo(String cardNo) {
		this.cardNo = cardNo;
	}

	public String getCardType() {
		return this.cardType;
	}
	public void setCardType(String cardType) {
		this.cardType = cardType;
	}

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

	public String getPatientName() {
		return this.patientName;
	}
	public void setPatientName(String patientName) {
		this.patientName = patientName;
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
