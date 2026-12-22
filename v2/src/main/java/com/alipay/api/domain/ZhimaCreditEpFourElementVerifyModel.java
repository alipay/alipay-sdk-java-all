package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 企业四要素核验服务新版
 *
 * @author auto create
 * @since 1.0, 2026-12-10 12:08:28
 */
public class ZhimaCreditEpFourElementVerifyModel extends AlipayObject {

	private static final long serialVersionUID = 8191154644348434287L;

	/**
	 * 业务请求唯一标识
	 */
	@ApiField("biz_no")
	private String bizNo;

	/**
	 * 企业统一社会信用代码
	 */
	@ApiField("credit_code")
	private String creditCode;

	/**
	 * 企业名称
	 */
	@ApiField("ent_name")
	private String entName;

	/**
	 * 法人证件号
	 */
	@ApiField("fr_cert_no")
	private String frCertNo;

	/**
	 * 法人证件号md5值
	 */
	@ApiField("fr_cert_no_md_5")
	private String frCertNoMd5;

	/**
	 * 法人证件号SHA256值
	 */
	@ApiField("fr_cert_no_sha_256")
	private String frCertNoSha256;

	/**
	 * 法人姓名
	 */
	@ApiField("fr_name")
	private String frName;

	/**
	 * 产品码
	 */
	@ApiField("product_code")
	private String productCode;

	/**
	 * 企业注册号
	 */
	@ApiField("reg_no")
	private String regNo;

	public String getBizNo() {
		return this.bizNo;
	}
	public void setBizNo(String bizNo) {
		this.bizNo = bizNo;
	}

	public String getCreditCode() {
		return this.creditCode;
	}
	public void setCreditCode(String creditCode) {
		this.creditCode = creditCode;
	}

	public String getEntName() {
		return this.entName;
	}
	public void setEntName(String entName) {
		this.entName = entName;
	}

	public String getFrCertNo() {
		return this.frCertNo;
	}
	public void setFrCertNo(String frCertNo) {
		this.frCertNo = frCertNo;
	}

	public String getFrCertNoMd5() {
		return this.frCertNoMd5;
	}
	public void setFrCertNoMd5(String frCertNoMd5) {
		this.frCertNoMd5 = frCertNoMd5;
	}

	public String getFrCertNoSha256() {
		return this.frCertNoSha256;
	}
	public void setFrCertNoSha256(String frCertNoSha256) {
		this.frCertNoSha256 = frCertNoSha256;
	}

	public String getFrName() {
		return this.frName;
	}
	public void setFrName(String frName) {
		this.frName = frName;
	}

	public String getProductCode() {
		return this.productCode;
	}
	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}

	public String getRegNo() {
		return this.regNo;
	}
	public void setRegNo(String regNo) {
		this.regNo = regNo;
	}

}
