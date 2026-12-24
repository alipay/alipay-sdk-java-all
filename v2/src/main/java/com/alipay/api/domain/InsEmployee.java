package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 保险域内企业员工模型
 *
 * @author auto create
 * @since 1.0, 2026-12-15 17:22:52
 */
public class InsEmployee extends AlipayObject {

	private static final long serialVersionUID = 3185153165846888575L;

	/**
	 * 证件名称
	 */
	@ApiField("cert_name")
	private String certName;

	/**
	 * 证件号码
	 */
	@ApiField("cert_no")
	private String certNo;

	/**
	 * 证件类型（数字字符串）, 10: 身份证 23:统一社会代码
	 */
	@ApiField("cert_type")
	private String certType;

	/**
	 * 员工工种信息
	 */
	@ApiField("job")
	private String job;

	/**
	 * 职业代码
	 */
	@ApiField("job_code")
	private String jobCode;

	/**
	 * 职业级别。 第一级：1 第二级：2 ...
	 */
	@ApiField("job_level")
	private String jobLevel;

	/**
	 * 业务幂等单号
	 */
	@ApiField("out_employee_biz_no")
	private String outEmployeeBizNo;

	/**
	 * 外部员工id
	 */
	@ApiField("out_employee_id")
	private String outEmployeeId;

	/**
	 * 电话号码
	 */
	@ApiField("phone")
	private String phone;

	/**
	 * 职业一级分类，不同渠道方和保司，分类标准可能不同，根据实际约定传值
	 */
	@ApiField("position_level_one")
	private String positionLevelOne;

	/**
	 * 职业三级分类，不同渠道方和保司，分类标准可能不同，根据实际约定传值
	 */
	@ApiField("position_level_three")
	private String positionLevelThree;

	/**
	 * 职业二级分类，不同渠道方和保司，分类标准可能不同，根据实际约定传值
	 */
	@ApiField("position_level_two")
	private String positionLevelTwo;

	public String getCertName() {
		return this.certName;
	}
	public void setCertName(String certName) {
		this.certName = certName;
	}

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

	public String getJob() {
		return this.job;
	}
	public void setJob(String job) {
		this.job = job;
	}

	public String getJobCode() {
		return this.jobCode;
	}
	public void setJobCode(String jobCode) {
		this.jobCode = jobCode;
	}

	public String getJobLevel() {
		return this.jobLevel;
	}
	public void setJobLevel(String jobLevel) {
		this.jobLevel = jobLevel;
	}

	public String getOutEmployeeBizNo() {
		return this.outEmployeeBizNo;
	}
	public void setOutEmployeeBizNo(String outEmployeeBizNo) {
		this.outEmployeeBizNo = outEmployeeBizNo;
	}

	public String getOutEmployeeId() {
		return this.outEmployeeId;
	}
	public void setOutEmployeeId(String outEmployeeId) {
		this.outEmployeeId = outEmployeeId;
	}

	public String getPhone() {
		return this.phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getPositionLevelOne() {
		return this.positionLevelOne;
	}
	public void setPositionLevelOne(String positionLevelOne) {
		this.positionLevelOne = positionLevelOne;
	}

	public String getPositionLevelThree() {
		return this.positionLevelThree;
	}
	public void setPositionLevelThree(String positionLevelThree) {
		this.positionLevelThree = positionLevelThree;
	}

	public String getPositionLevelTwo() {
		return this.positionLevelTwo;
	}
	public void setPositionLevelTwo(String positionLevelTwo) {
		this.positionLevelTwo = positionLevelTwo;
	}

}
