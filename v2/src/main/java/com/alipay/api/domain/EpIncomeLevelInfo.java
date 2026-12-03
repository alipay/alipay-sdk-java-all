package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 数据明细
 *
 * @author auto create
 * @since 1.0, 2026-12-02 16:38:00
 */
public class EpIncomeLevelInfo extends AlipayObject {

	private static final long serialVersionUID = 5383196853425447812L;

	/**
	 * 企业18位统一社会信用代码
	 */
	@ApiField("credit_code")
	private String creditCode;

	/**
	 * 企业人员规模（区间）
	 */
	@ApiField("employee_scale")
	private String employeeScale;

	/**
	 * 企业名称
	 */
	@ApiField("ent_name")
	private String entName;

	/**
	 * 登记状态
	 */
	@ApiField("ent_status")
	private String entStatus;

	/**
	 * 企业类型
	 */
	@ApiField("ent_type")
	private String entType;

	/**
	 * 成立日期
	 */
	@ApiField("es_date")
	private String esDate;

	/**
	 * 法定代表人
	 */
	@ApiField("fr_name")
	private String frName;

	/**
	 * 综合经营规模等级（1~7）
	 */
	@ApiField("income_level")
	private String incomeLevel;

	/**
	 * 二级行业代码
	 */
	@ApiField("industry_l_2_code")
	private String industryL2Code;

	/**
	 * 二级行业名称
	 */
	@ApiField("industry_l_2_name")
	private String industryL2Name;

	/**
	 * 四级行业代码
	 */
	@ApiField("industry_l_4_code")
	private String industryL4Code;

	/**
	 * 四级行业名称
	 */
	@ApiField("industry_l_4_name")
	private String industryL4Name;

	/**
	 * 经营范围
	 */
	@ApiField("oprt_scope")
	private String oprtScope;

	/**
	 * 注册地址
	 */
	@ApiField("reg_addr")
	private String regAddr;

	/**
	 * 注册资本
	 */
	@ApiField("reg_cap")
	private String regCap;

	/**
	 * 企业15位注册号
	 */
	@ApiField("reg_no")
	private String regNo;

	/**
	 * 登记机关
	 */
	@ApiField("reg_org")
	private String regOrg;

	public String getCreditCode() {
		return this.creditCode;
	}
	public void setCreditCode(String creditCode) {
		this.creditCode = creditCode;
	}

	public String getEmployeeScale() {
		return this.employeeScale;
	}
	public void setEmployeeScale(String employeeScale) {
		this.employeeScale = employeeScale;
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

	public String getIncomeLevel() {
		return this.incomeLevel;
	}
	public void setIncomeLevel(String incomeLevel) {
		this.incomeLevel = incomeLevel;
	}

	public String getIndustryL2Code() {
		return this.industryL2Code;
	}
	public void setIndustryL2Code(String industryL2Code) {
		this.industryL2Code = industryL2Code;
	}

	public String getIndustryL2Name() {
		return this.industryL2Name;
	}
	public void setIndustryL2Name(String industryL2Name) {
		this.industryL2Name = industryL2Name;
	}

	public String getIndustryL4Code() {
		return this.industryL4Code;
	}
	public void setIndustryL4Code(String industryL4Code) {
		this.industryL4Code = industryL4Code;
	}

	public String getIndustryL4Name() {
		return this.industryL4Name;
	}
	public void setIndustryL4Name(String industryL4Name) {
		this.industryL4Name = industryL4Name;
	}

	public String getOprtScope() {
		return this.oprtScope;
	}
	public void setOprtScope(String oprtScope) {
		this.oprtScope = oprtScope;
	}

	public String getRegAddr() {
		return this.regAddr;
	}
	public void setRegAddr(String regAddr) {
		this.regAddr = regAddr;
	}

	public String getRegCap() {
		return this.regCap;
	}
	public void setRegCap(String regCap) {
		this.regCap = regCap;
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

}
