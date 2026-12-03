package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 先采后付资方通知
 *
 * @author auto create
 * @since 1.0, 2026-11-26 17:13:01
 */
public class AlipayTradeCreditFundloanNotifyModel extends AlipayObject {

	private static final long serialVersionUID = 2718165651614852777L;

	/**
	 * ca开通状态
	 */
	@ApiField("ca_status")
	private String caStatus;

	/**
	 * 仅建档审核失败返回该字段
	 */
	@ApiField("check_desc")
	private String checkDesc;

	/**
	 * 企业ID
	 */
	@ApiField("company_id")
	private String companyId;

	/**
	 * 企业名称
	 */
	@ApiField("company_name")
	private String companyName;

	/**
	 * 如建档状态为审核通过则返回本字段
未激活：AUTH0001
激活：AUTH0003
可展业的判断条件：建档状态=审核通过&激活状态=激活
	 */
	@ApiField("company_user_status")
	private String companyUserStatus;

	/**
	 * ca开通失败原因
	 */
	@ApiField("fail_reason")
	private String failReason;

	/**
	 * 企业手机号
	 */
	@ApiField("phone")
	private String phone;

	/**
	 * 大B卖家名称
	 */
	@ApiField("project_name")
	private String projectName;

	/**
	 * 企业统一社会信用证
	 */
	@ApiField("social_unified_code")
	private String socialUnifiedCode;

	/**
	 * CUSTS001:待审核
CUSTS002:审核中
CUSTS003:审核通过
CUSTS004:审核不通过
CUSTS005:待客户确认
404：没有查询到企业信息
	 */
	@ApiField("status")
	private String status;

	public String getCaStatus() {
		return this.caStatus;
	}
	public void setCaStatus(String caStatus) {
		this.caStatus = caStatus;
	}

	public String getCheckDesc() {
		return this.checkDesc;
	}
	public void setCheckDesc(String checkDesc) {
		this.checkDesc = checkDesc;
	}

	public String getCompanyId() {
		return this.companyId;
	}
	public void setCompanyId(String companyId) {
		this.companyId = companyId;
	}

	public String getCompanyName() {
		return this.companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getCompanyUserStatus() {
		return this.companyUserStatus;
	}
	public void setCompanyUserStatus(String companyUserStatus) {
		this.companyUserStatus = companyUserStatus;
	}

	public String getFailReason() {
		return this.failReason;
	}
	public void setFailReason(String failReason) {
		this.failReason = failReason;
	}

	public String getPhone() {
		return this.phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getProjectName() {
		return this.projectName;
	}
	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}

	public String getSocialUnifiedCode() {
		return this.socialUnifiedCode;
	}
	public void setSocialUnifiedCode(String socialUnifiedCode) {
		this.socialUnifiedCode = socialUnifiedCode;
	}

	public String getStatus() {
		return this.status;
	}
	public void setStatus(String status) {
		this.status = status;
	}

}
