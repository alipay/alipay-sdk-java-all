package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 结果
 *
 * @author auto create
 * @since 1.0, 2026-12-02 17:53:04
 */
public class CustomerCheckInfoDTO extends AlipayObject {

	private static final long serialVersionUID = 3256191226766675483L;

	/**
	 * BD部分
	 */
	@ApiField("bd_dept_name")
	private String bdDeptName;

	/**
	 * BD花名
	 */
	@ApiField("bd_name")
	private String bdName;

	/**
	 * BD工号
	 */
	@ApiField("bd_work_no")
	private String bdWorkNo;

	/**
	 * 合作实体编码
	 */
	@ApiField("bid")
	private String bid;

	/**
	 * 客户编码
	 */
	@ApiField("cid")
	private String cid;

	/**
	 * 客户常用名
	 */
	@ApiField("customer_short_name")
	private String customerShortName;

	/**
	 * 统一社会信用代码
	 */
	@ApiField("ep_cert_no")
	private String epCertNo;

	/**
	 * 客户名称
	 */
	@ApiField("ep_name")
	private String epName;

	/**
	 * 匹配类型
	 */
	@ApiField("match_type")
	private String matchType;

	public String getBdDeptName() {
		return this.bdDeptName;
	}
	public void setBdDeptName(String bdDeptName) {
		this.bdDeptName = bdDeptName;
	}

	public String getBdName() {
		return this.bdName;
	}
	public void setBdName(String bdName) {
		this.bdName = bdName;
	}

	public String getBdWorkNo() {
		return this.bdWorkNo;
	}
	public void setBdWorkNo(String bdWorkNo) {
		this.bdWorkNo = bdWorkNo;
	}

	public String getBid() {
		return this.bid;
	}
	public void setBid(String bid) {
		this.bid = bid;
	}

	public String getCid() {
		return this.cid;
	}
	public void setCid(String cid) {
		this.cid = cid;
	}

	public String getCustomerShortName() {
		return this.customerShortName;
	}
	public void setCustomerShortName(String customerShortName) {
		this.customerShortName = customerShortName;
	}

	public String getEpCertNo() {
		return this.epCertNo;
	}
	public void setEpCertNo(String epCertNo) {
		this.epCertNo = epCertNo;
	}

	public String getEpName() {
		return this.epName;
	}
	public void setEpName(String epName) {
		this.epName = epName;
	}

	public String getMatchType() {
		return this.matchType;
	}
	public void setMatchType(String matchType) {
		this.matchType = matchType;
	}

}
