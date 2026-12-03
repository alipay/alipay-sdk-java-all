package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 用户信息
 *
 * @author auto create
 * @since 1.0, 2026-11-17 10:06:02
 */
public class CaCertApplyUser extends AlipayObject {

	private static final long serialVersionUID = 8381172856473937124L;

	/**
	 * 用户证件号码
	 */
	@ApiField("cert_no")
	private String certNo;

	/**
	 * 枚举值,含义,适用用户类型;ID_CARD,居民身份证,个人;MILITARY_ID,军官证,个人;PASSPORT,护照,个人;BUSINESS_LICENSE,营业执照,企业
	 */
	@ApiField("cert_type")
	private String certType;

	/**
	 * 法人身份证号；企业使用法人人脸核身产品时必填，其他场景按产品要求校验
	 */
	@ApiField("legal_person_id_no")
	private String legalPersonIdNo;

	/**
	 * 法人姓名；企业使用法人人脸核身产品时必填，其他场景按产品要求校验
	 */
	@ApiField("legal_person_name")
	private String legalPersonName;

	/**
	 * 个人姓名或企业名称
	 */
	@ApiField("user_name")
	private String userName;

	/**
	 * 用户的user号
	 */
	@ApiField("user_no")
	private String userNo;

	/**
	 * 用户类型：PERSON（个人）、ENTERPRISE（企业）
	 */
	@ApiField("user_type")
	private String userType;

	public String getCertNo() {
		return this.certNo;
	}
	public void setCertNo(String certNo) {
		this.certNo = certNo;
	}

	public String getCertType() {
		return this.certType;
	}
	public void setCertType(String certType) {
		this.certType = certType;
	}

	public String getLegalPersonIdNo() {
		return this.legalPersonIdNo;
	}
	public void setLegalPersonIdNo(String legalPersonIdNo) {
		this.legalPersonIdNo = legalPersonIdNo;
	}

	public String getLegalPersonName() {
		return this.legalPersonName;
	}
	public void setLegalPersonName(String legalPersonName) {
		this.legalPersonName = legalPersonName;
	}

	public String getUserName() {
		return this.userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getUserNo() {
		return this.userNo;
	}
	public void setUserNo(String userNo) {
		this.userNo = userNo;
	}

	public String getUserType() {
		return this.userType;
	}
	public void setUserType(String userType) {
		this.userType = userType;
	}

}
