package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 四要素基本信息模型
 *
 * @author auto create
 * @since 1.0, 2026-12-10 12:08:28
 */
public class EpFourElementBasicInfo extends AlipayObject {

	private static final long serialVersionUID = 3677389929744356713L;

	/**
	 * 企业注册地址
	 */
	@ApiField("address")
	private String address;

	/**
	 * 核准日期
	 */
	@ApiField("appr_date")
	private String apprDate;

	/**
	 * 注销日期
	 */
	@ApiField("cancel_date")
	private String cancelDate;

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
	 * 企业经营状态
	 */
	@ApiField("ent_status")
	private String entStatus;

	/**
	 * 企业类型
	 */
	@ApiField("ent_type")
	private String entType;

	/**
	 * 开业日期
	 */
	@ApiField("es_date")
	private String esDate;

	/**
	 * 法人姓名
	 */
	@ApiField("fr_name")
	private String frName;

	/**
	 * 国民经济行业代码
	 */
	@ApiField("industry_code")
	private String industryCode;

	/**
	 * 国民经济行业名称
	 */
	@ApiField("industry_name")
	private String industryName;

	/**
	 * 国民经济行业门类代码
	 */
	@ApiField("industry_phy_code")
	private String industryPhyCode;

	/**
	 * 国民经济行业门类名称
	 */
	@ApiField("industry_phy_name")
	private String industryPhyName;

	/**
	 * 营业期限开始日期
	 */
	@ApiField("open_from")
	private String openFrom;

	/**
	 * 营业期限结束日期
	 */
	@ApiField("open_to")
	private String openTo;

	/**
	 * 企业经营范围
	 */
	@ApiField("operate_scope")
	private String operateScope;

	/**
	 * 注册资本，单位万元
	 */
	@ApiField("reg_cap")
	private String regCap;

	/**
	 * 注册币种
	 */
	@ApiField("reg_cap_cur")
	private String regCapCur;

	/**
	 * 企业注册号
	 */
	@ApiField("reg_no")
	private String regNo;

	/**
	 * 企业登记机关
	 */
	@ApiField("reg_org")
	private String regOrg;

	/**
	 * 吊销日期
	 */
	@ApiField("revoke_date")
	private String revokeDate;

	public String getAddress() {
		return this.address;
	}
	public void setAddress(String address) {
		this.address = address;
	}

	public String getApprDate() {
		return this.apprDate;
	}
	public void setApprDate(String apprDate) {
		this.apprDate = apprDate;
	}

	public String getCancelDate() {
		return this.cancelDate;
	}
	public void setCancelDate(String cancelDate) {
		this.cancelDate = cancelDate;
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

	public String getEntStatus() {
		return this.entStatus;
	}
	public void setEntStatus(String entStatus) {
		this.entStatus = entStatus;
	}

	public String getEntType() {
		return this.entType;
	}
	public void setEntType(String entType) {
		this.entType = entType;
	}

	public String getEsDate() {
		return this.esDate;
	}
	public void setEsDate(String esDate) {
		this.esDate = esDate;
	}

	public String getFrName() {
		return this.frName;
	}
	public void setFrName(String frName) {
		this.frName = frName;
	}

	public String getIndustryCode() {
		return this.industryCode;
	}
	public void setIndustryCode(String industryCode) {
		this.industryCode = industryCode;
	}

	public String getIndustryName() {
		return this.industryName;
	}
	public void setIndustryName(String industryName) {
		this.industryName = industryName;
	}

	public String getIndustryPhyCode() {
		return this.industryPhyCode;
	}
	public void setIndustryPhyCode(String industryPhyCode) {
		this.industryPhyCode = industryPhyCode;
	}

	public String getIndustryPhyName() {
		return this.industryPhyName;
	}
	public void setIndustryPhyName(String industryPhyName) {
		this.industryPhyName = industryPhyName;
	}

	public String getOpenFrom() {
		return this.openFrom;
	}
	public void setOpenFrom(String openFrom) {
		this.openFrom = openFrom;
	}

	public String getOpenTo() {
		return this.openTo;
	}
	public void setOpenTo(String openTo) {
		this.openTo = openTo;
	}

	public String getOperateScope() {
		return this.operateScope;
	}
	public void setOperateScope(String operateScope) {
		this.operateScope = operateScope;
	}

	public String getRegCap() {
		return this.regCap;
	}
	public void setRegCap(String regCap) {
		this.regCap = regCap;
	}

	public String getRegCapCur() {
		return this.regCapCur;
	}
	public void setRegCapCur(String regCapCur) {
		this.regCapCur = regCapCur;
	}

	public String getRegNo() {
		return this.regNo;
	}
	public void setRegNo(String regNo) {
		this.regNo = regNo;
	}

	public String getRegOrg() {
		return this.regOrg;
	}
	public void setRegOrg(String regOrg) {
		this.regOrg = regOrg;
	}

	public String getRevokeDate() {
		return this.revokeDate;
	}
	public void setRevokeDate(String revokeDate) {
		this.revokeDate = revokeDate;
	}

}
