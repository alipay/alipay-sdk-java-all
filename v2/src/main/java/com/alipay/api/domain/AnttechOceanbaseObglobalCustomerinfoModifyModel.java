package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 更新客户信息
 *
 * @author auto create
 * @since 1.0, 2026-11-17 22:03:00
 */
public class AnttechOceanbaseObglobalCustomerinfoModifyModel extends AlipayObject {

	private static final long serialVersionUID = 1598939696469712687L;

	/**
	 * BD工号
	 */
	@ApiField("bd")
	private String bd;

	/**
	 * 海图客户编码
	 */
	@ApiField("cid")
	private String cid;

	/**
	 * 客户常用名
	 */
	@ApiField("customer_short_name")
	private String customerShortName;

	/**
	 * 客户来源
	 */
	@ApiField("customer_source")
	private String customerSource;

	/**
	 * 客户所属行业
	 */
	@ApiField("industry")
	private String industry;

	/**
	 * 备注
	 */
	@ApiField("memo")
	private String memo;

	/**
	 * 操作人工号
	 */
	@ApiField("operator")
	private String operator;

	public String getBd() {
		return this.bd;
	}
	public void setBd(String bd) {
		this.bd = bd;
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

	public String getCustomerSource() {
		return this.customerSource;
	}
	public void setCustomerSource(String customerSource) {
		this.customerSource = customerSource;
	}

	public String getIndustry() {
		return this.industry;
	}
	public void setIndustry(String industry) {
		this.industry = industry;
	}

	public String getMemo() {
		return this.memo;
	}
	public void setMemo(String memo) {
		this.memo = memo;
	}

	public String getOperator() {
		return this.operator;
	}
	public void setOperator(String operator) {
		this.operator = operator;
	}

}
