package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 人群身份认证管理接口
 *
 * @author auto create
 * @since 1.0, 2026-11-25 10:31:49
 */
public class AlipayCommerceTransportCrowdidentitySendModel extends AlipayObject {

	private static final long serialVersionUID = 2187694483232211527L;

	/**
	 * 长安通认证平台
	 */
	@ApiField("auth_provider")
	private String authProvider;

	/**
	 * 乘车码的卡号信息
	 */
	@ApiField("card_no")
	private String cardNo;

	/**
	 * 认证卡类型
	 */
	@ApiField("card_type")
	private String cardType;

	/**
	 * 业主加密后的证件号
	 */
	@ApiField("encrypted_id_card_no")
	private String encryptedIdCardNo;

	/**
	 * 用户人群身份认证的类型标识，用于区分不同人群
	 */
	@ApiField("identification_type")
	private String identificationType;

	/**
	 * 用于标记支付宝用户在应用下的唯一标识
	 */
	@ApiField("open_id")
	private String openId;

	/**
	 * 用于人群身份接口的操作饿离线
	 */
	@ApiField("operate_type")
	private String operateType;

	/**
	 * OpenID 所属的应用 AppId
	 */
	@ApiField("trans_app_id")
	private String transAppId;

	/**
	 * 支付宝用户的OpenID，用于标识用户身份
	 */
	@ApiField("trans_open_id")
	private String transOpenId;

	/**
	 * 支付宝用户的userId。
	 */
	@ApiField("user_id")
	private String userId;

	public String getAuthProvider() {
		return this.authProvider;
	}
	public void setAuthProvider(String authProvider) {
		this.authProvider = authProvider;
	}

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

	public String getEncryptedIdCardNo() {
		return this.encryptedIdCardNo;
	}
	public void setEncryptedIdCardNo(String encryptedIdCardNo) {
		this.encryptedIdCardNo = encryptedIdCardNo;
	}

	public String getIdentificationType() {
		return this.identificationType;
	}
	public void setIdentificationType(String identificationType) {
		this.identificationType = identificationType;
	}

	public String getOpenId() {
		return this.openId;
	}
	public void setOpenId(String openId) {
		this.openId = openId;
	}

	public String getOperateType() {
		return this.operateType;
	}
	public void setOperateType(String operateType) {
		this.operateType = operateType;
	}

	public String getTransAppId() {
		return this.transAppId;
	}
	public void setTransAppId(String transAppId) {
		this.transAppId = transAppId;
	}

	public String getTransOpenId() {
		return this.transOpenId;
	}
	public void setTransOpenId(String transOpenId) {
		this.transOpenId = transOpenId;
	}

	public String getUserId() {
		return this.userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}

}
