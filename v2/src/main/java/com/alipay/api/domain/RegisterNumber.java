package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 挂号号源信息
 *
 * @author auto create
 * @since 1.0, 2026-11-18 15:15:01
 */
public class RegisterNumber extends AlipayObject {

	private static final long serialVersionUID = 6617663848777968619L;

	/**
	 * 科室id
	 */
	@ApiField("department_id")
	private String departmentId;

	/**
	 * 医生id
	 */
	@ApiField("doctor_id")
	private String doctorId;

	/**
	 * 医院id
	 */
	@ApiField("hospital_id")
	private String hospitalId;

	/**
	 * 服务商编码
	 */
	@ApiField("isv_code")
	private String isvCode;

	/**
	 * 号源id集合
	 */
	@ApiListField("number_ids")
	@ApiField("string")
	private List<String> numberIds;

	/**
	 * 号源序号集合
	 */
	@ApiListField("number_seq_nos")
	@ApiField("string")
	private List<String> numberSeqNos;

	/**
	 * 号源排班标签描述
	 */
	@ApiField("number_tag_desc")
	private String numberTagDesc;

	/**
	 * 时段   上午    下午    晚上
	 */
	@ApiField("period")
	private String period;

	/**
	 * 平台编码
	 */
	@ApiField("platform_code")
	private String platformCode;

	/**
	 * 就诊日期
	 */
	@ApiField("register_date")
	private String registerDate;

	/**
	 * 挂号费
	 */
	@ApiField("register_fee")
	private String registerFee;

	/**
	 * 排班id
	 */
	@ApiField("register_id")
	private String registerId;

	/**
	 * 就诊时间 08:36-09:36 或者  08:36
	 */
	@ApiField("register_time")
	private String registerTime;

	/**
	 * 挂号费单位
	 */
	@ApiField("unit")
	private String unit;

	/**
	 * 初复诊类型 INITIAL_VISIT：初诊 FOLLOW_UP：复诊 INITIAL_AND_FOLLOW_UP：初诊/ 复诊
	 */
	@ApiField("visit_type")
	private String visitType;

	/**
	 * 初复诊类型描述
INITIAL_VISIT:仅初诊 
FOLLOW_UP:仅复诊
INITIAL_AND_FOLLOW_UP: 初复诊均可
	 */
	@ApiField("visit_type_desc")
	private String visitTypeDesc;

	public String getDepartmentId() {
		return this.departmentId;
	}
	public void setDepartmentId(String departmentId) {
		this.departmentId = departmentId;
	}

	public String getDoctorId() {
		return this.doctorId;
	}
	public void setDoctorId(String doctorId) {
		this.doctorId = doctorId;
	}

	public String getHospitalId() {
		return this.hospitalId;
	}
	public void setHospitalId(String hospitalId) {
		this.hospitalId = hospitalId;
	}

	public String getIsvCode() {
		return this.isvCode;
	}
	public void setIsvCode(String isvCode) {
		this.isvCode = isvCode;
	}

	public List<String> getNumberIds() {
		return this.numberIds;
	}
	public void setNumberIds(List<String> numberIds) {
		this.numberIds = numberIds;
	}

	public List<String> getNumberSeqNos() {
		return this.numberSeqNos;
	}
	public void setNumberSeqNos(List<String> numberSeqNos) {
		this.numberSeqNos = numberSeqNos;
	}

	public String getNumberTagDesc() {
		return this.numberTagDesc;
	}
	public void setNumberTagDesc(String numberTagDesc) {
		this.numberTagDesc = numberTagDesc;
	}

	public String getPeriod() {
		return this.period;
	}
	public void setPeriod(String period) {
		this.period = period;
	}

	public String getPlatformCode() {
		return this.platformCode;
	}
	public void setPlatformCode(String platformCode) {
		this.platformCode = platformCode;
	}

	public String getRegisterDate() {
		return this.registerDate;
	}
	public void setRegisterDate(String registerDate) {
		this.registerDate = registerDate;
	}

	public String getRegisterFee() {
		return this.registerFee;
	}
	public void setRegisterFee(String registerFee) {
		this.registerFee = registerFee;
	}

	public String getRegisterId() {
		return this.registerId;
	}
	public void setRegisterId(String registerId) {
		this.registerId = registerId;
	}

	public String getRegisterTime() {
		return this.registerTime;
	}
	public void setRegisterTime(String registerTime) {
		this.registerTime = registerTime;
	}

	public String getUnit() {
		return this.unit;
	}
	public void setUnit(String unit) {
		this.unit = unit;
	}

	public String getVisitType() {
		return this.visitType;
	}
	public void setVisitType(String visitType) {
		this.visitType = visitType;
	}

	public String getVisitTypeDesc() {
		return this.visitTypeDesc;
	}
	public void setVisitTypeDesc(String visitTypeDesc) {
		this.visitTypeDesc = visitTypeDesc;
	}

}
