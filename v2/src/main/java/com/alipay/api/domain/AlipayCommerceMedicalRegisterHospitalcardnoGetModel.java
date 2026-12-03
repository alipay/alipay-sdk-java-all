package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 查询医院就诊卡号信息
 *
 * @author auto create
 * @since 1.0, 2026-11-16 15:17:59
 */
public class AlipayCommerceMedicalRegisterHospitalcardnoGetModel extends AlipayObject {

	private static final long serialVersionUID = 3358446478819132476L;

	/**
	 * 支付宝用户ID
	 */
	@ApiField("alipay_user_id")
	private String alipayUserId;

	/**
	 * 来源渠道， 健康管家渠道码：HEALTH_BUTLER_REGISTER 安诊儿： AN_ZHEN_ER_REGISTER 挂号频道： CHANNEL_SEARCH_REGISTER SINGLE_HOS_NFYKDZJ 珠江医院（扁鹊单院版）
	 */
	@ApiField("channel")
	private String channel;

	/**
	 * 城市编码
	 */
	@ApiField("city_code")
	private String cityCode;

	/**
	 * 医院id
	 */
	@ApiField("hospital_id")
	private String hospitalId;

	/**
	 * 服务商编码
	 */
	@ApiField("isv_code")
	private String isvCode;

	/**
	 * 用于标记支付宝用户在应用下的唯一标识
	 */
	@ApiField("open_id")
	private String openId;

	/**
	 * 就诊人id分
2099开头支付宝域内就诊人，和扁鹊就诊人BQ开头
	 */
	@ApiField("patient_id")
	private String patientId;

	/**
	 * 平台编码
	 */
	@ApiField("platform_code")
	private String platformCode;

	/**
	 * 医院就诊卡号查询请求属性
	 */
	@ApiField("req_prop")
	private String reqProp;

	/**
	 * 场景编码，枚举值 管家APP: HEALTH_BUTLER_APP 管家小程序：HEALTH_BUTLER 安诊儿APP: AN_ZHEN_ER_APP 安诊儿小程序 AN_ZHEN_ER 挂号频道小程序 CHANNEL_SEARCH_REGISTER SINGLE_HOS_NFYKDZJ_APP_SCENE 珠江医院（扁鹊单院版APP） SINGLE_HOS_NFYKDZJ_SCENE 珠江医院（扁鹊单院版小程序）
	 */
	@ApiField("scene_code")
	private String sceneCode;

	public String getAlipayUserId() {
		return this.alipayUserId;
	}
	public void setAlipayUserId(String alipayUserId) {
		this.alipayUserId = alipayUserId;
	}

	public String getChannel() {
		return this.channel;
	}
	public void setChannel(String channel) {
		this.channel = channel;
	}

	public String getCityCode() {
		return this.cityCode;
	}
	public void setCityCode(String cityCode) {
		this.cityCode = cityCode;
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

	public String getReqProp() {
		return this.reqProp;
	}
	public void setReqProp(String reqProp) {
		this.reqProp = reqProp;
	}

	public String getSceneCode() {
		return this.sceneCode;
	}
	public void setSceneCode(String sceneCode) {
		this.sceneCode = sceneCode;
	}

}
