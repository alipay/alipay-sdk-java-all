package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 企业业务订正企业信息，包含企业、组织、认证记录和当前账号关系。用于查询和预检响应。
 *
 * @author auto create
 * @since 1.0, 2026-12-11 14:16:39
 */
public class EnterpriseCorrectionEntityDTO extends AlipayObject {

	private static final long serialVersionUID = 5548495626989591563L;

	/**
	 * 当前申请人关联的手机号或邮箱，无法确定时省略。
	 */
	@ApiField("applicant_account")
	private String applicantAccount;

	/**
	 * 当前企业认证申请人的 OceanBase 通行证 ID，无法确定时省略。
	 */
	@ApiField("applicant_uid")
	private String applicantUid;

	/**
	 * 企业对应的商业客户 BID，缺少关联时省略。
	 */
	@ApiField("bid")
	private String bid;

	/**
	 * 本地企业当前证件号码，缺失时省略。
	 */
	@ApiField("cert_no")
	private String certNo;

	/**
	 * 本地企业实体 ID，使用字符串表示。
	 */
	@ApiField("entity_id")
	private String entityId;

	/**
	 * 企业当前名称。
	 */
	@ApiField("entity_name")
	private String entityName;

	/**
	 * 查询时发现的企业关系问题。无问题时为空列表或省略。
	 */
	@ApiListField("issues")
	@ApiField("string")
	private List<String> issues;

	/**
	 * 当前 MASTER 关联的手机号或邮箱，无法确定时省略。
	 */
	@ApiField("master_account")
	private String masterAccount;

	/**
	 * 当前企业 MASTER 的 OceanBase 通行证 ID，无法确定时省略。
	 */
	@ApiField("master_uid")
	private String masterUid;

	/**
	 * 关联组织的唯一标识，缺少组织关系时省略。
	 */
	@ApiField("org_id")
	private String orgId;

	/**
	 * 当前关联组织的名称，缺少组织关系时省略。
	 */
	@ApiField("org_name")
	private String orgName;

	/**
	 * 当前组织 Owner 的手机号或邮箱，无法确定时省略。
	 */
	@ApiField("owner_account")
	private String ownerAccount;

	/**
	 * 当前组织 Owner 的 OceanBase 通行证 ID，无法确定时省略。
	 */
	@ApiField("owner_uid")
	private String ownerUid;

	/**
	 * 企业当前认证记录标识，无法定位当前记录时省略。
	 */
	@ApiField("record_id")
	private String recordId;

	public String getApplicantAccount() {
		return this.applicantAccount;
	}
	public void setApplicantAccount(String applicantAccount) {
		this.applicantAccount = applicantAccount;
	}

	public String getApplicantUid() {
		return this.applicantUid;
	}
	public void setApplicantUid(String applicantUid) {
		this.applicantUid = applicantUid;
	}

	public String getBid() {
		return this.bid;
	}
	public void setBid(String bid) {
		this.bid = bid;
	}

	public String getCertNo() {
		return this.certNo;
	}
	public void setCertNo(String certNo) {
		this.certNo = certNo;
	}

	public String getEntityId() {
		return this.entityId;
	}
	public void setEntityId(String entityId) {
		this.entityId = entityId;
	}

	public String getEntityName() {
		return this.entityName;
	}
	public void setEntityName(String entityName) {
		this.entityName = entityName;
	}

	public List<String> getIssues() {
		return this.issues;
	}
	public void setIssues(List<String> issues) {
		this.issues = issues;
	}

	public String getMasterAccount() {
		return this.masterAccount;
	}
	public void setMasterAccount(String masterAccount) {
		this.masterAccount = masterAccount;
	}

	public String getMasterUid() {
		return this.masterUid;
	}
	public void setMasterUid(String masterUid) {
		this.masterUid = masterUid;
	}

	public String getOrgId() {
		return this.orgId;
	}
	public void setOrgId(String orgId) {
		this.orgId = orgId;
	}

	public String getOrgName() {
		return this.orgName;
	}
	public void setOrgName(String orgName) {
		this.orgName = orgName;
	}

	public String getOwnerAccount() {
		return this.ownerAccount;
	}
	public void setOwnerAccount(String ownerAccount) {
		this.ownerAccount = ownerAccount;
	}

	public String getOwnerUid() {
		return this.ownerUid;
	}
	public void setOwnerUid(String ownerUid) {
		this.ownerUid = ownerUid;
	}

	public String getRecordId() {
		return this.recordId;
	}
	public void setRecordId(String recordId) {
		this.recordId = recordId;
	}

}
