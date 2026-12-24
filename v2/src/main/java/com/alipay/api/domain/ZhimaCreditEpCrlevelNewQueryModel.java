package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 查询企业信用CR等级_焕新
 *
 * @author auto create
 * @since 1.0, 2026-12-11 14:43:02
 */
public class ZhimaCreditEpCrlevelNewQueryModel extends AlipayObject {

	private static final long serialVersionUID = 1699434172895691784L;

	/**
	 * 授权id
	 */
	@ApiField("auth_id")
	private String authId;

	/**
	 * 外部授权记录URL链接
	 */
	@ApiField("auth_url")
	private String authUrl;

	/**
	 * 企业名称
	 */
	@ApiField("ent_name")
	private String entName;

	/**
	 * 法人证件号
	 */
	@ApiField("person_cert_no")
	private String personCertNo;

	/**
	 * 法人名称
	 */
	@ApiField("person_name")
	private String personName;

	/**
	 * 产品码【EpCrLevelV2_BY_YEAR：包年、EpCrLevelV2_BY_ORDER：按次调用】
	 */
	@ApiField("product_code")
	private String productCode;

	/**
	 * 企业社会统一信用代码
	 */
	@ApiField("uscc")
	private String uscc;

	public String getAuthId() {
		return this.authId;
	}
	public void setAuthId(String authId) {
		this.authId = authId;
	}

	public String getAuthUrl() {
		return this.authUrl;
	}
	public void setAuthUrl(String authUrl) {
		this.authUrl = authUrl;
	}

	public String getEntName() {
		return this.entName;
	}
	public void setEntName(String entName) {
		this.entName = entName;
	}

	public String getPersonCertNo() {
		return this.personCertNo;
	}
	public void setPersonCertNo(String personCertNo) {
		this.personCertNo = personCertNo;
	}

	public String getPersonName() {
		return this.personName;
	}
	public void setPersonName(String personName) {
		this.personName = personName;
	}

	public String getProductCode() {
		return this.productCode;
	}
	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}

	public String getUscc() {
		return this.uscc;
	}
	public void setUscc(String uscc) {
		this.uscc = uscc;
	}

}
