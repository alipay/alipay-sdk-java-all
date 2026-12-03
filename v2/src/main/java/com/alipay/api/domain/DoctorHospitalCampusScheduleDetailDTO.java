package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 院区排班列表
 *
 * @author auto create
 * @since 1.0, 2026-11-30 15:44:21
 */
public class DoctorHospitalCampusScheduleDetailDTO extends AlipayObject {

	private static final long serialVersionUID = 6142127889623718152L;

	/**
	 * 科室排班信息
	 */
	@ApiListField("department_schedule_list")
	@ApiField("doctor_department_schedule_detail_d_t_o")
	private List<DoctorDepartmentScheduleDetailDTO> departmentScheduleList;

	/**
	 * 距离，单位: m
	 */
	@ApiField("distance")
	private String distance;

	/**
	 * 平台医生id
	 */
	@ApiField("doctor_id")
	private String doctorId;

	/**
	 * 灵知行业医院名称
	 */
	@ApiField("hos_name")
	private String hosName;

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
	 * 若numberDetailFlag为true, 优先展示号源明细页，反之，根据是否跳转isv页面标识 true: 需要跳转 false: 不需要跳转
	 */
	@ApiField("jump_isv_page_flag")
	private Boolean jumpIsvPageFlag;

	/**
	 * 是否有号源明细标识， true: 有 false: 没有
	 */
	@ApiField("number_detail_flag")
	private Boolean numberDetailFlag;

	/**
	 * 平台编码
	 */
	@ApiField("platform_code")
	private String platformCode;

	/**
	 * 院区简称
	 */
	@ApiField("sub_hospital_shore_name")
	private String subHospitalShoreName;

	/**
	 * 灵知院区医院编码
	 */
	@ApiField("sub_hospital_uniq_code")
	private String subHospitalUniqCode;

	public List<DoctorDepartmentScheduleDetailDTO> getDepartmentScheduleList() {
		return this.departmentScheduleList;
	}
	public void setDepartmentScheduleList(List<DoctorDepartmentScheduleDetailDTO> departmentScheduleList) {
		this.departmentScheduleList = departmentScheduleList;
	}

	public String getDistance() {
		return this.distance;
	}
	public void setDistance(String distance) {
		this.distance = distance;
	}

	public String getDoctorId() {
		return this.doctorId;
	}
	public void setDoctorId(String doctorId) {
		this.doctorId = doctorId;
	}

	public String getHosName() {
		return this.hosName;
	}
	public void setHosName(String hosName) {
		this.hosName = hosName;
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

	public Boolean getJumpIsvPageFlag() {
		return this.jumpIsvPageFlag;
	}
	public void setJumpIsvPageFlag(Boolean jumpIsvPageFlag) {
		this.jumpIsvPageFlag = jumpIsvPageFlag;
	}

	public Boolean getNumberDetailFlag() {
		return this.numberDetailFlag;
	}
	public void setNumberDetailFlag(Boolean numberDetailFlag) {
		this.numberDetailFlag = numberDetailFlag;
	}

	public String getPlatformCode() {
		return this.platformCode;
	}
	public void setPlatformCode(String platformCode) {
		this.platformCode = platformCode;
	}

	public String getSubHospitalShoreName() {
		return this.subHospitalShoreName;
	}
	public void setSubHospitalShoreName(String subHospitalShoreName) {
		this.subHospitalShoreName = subHospitalShoreName;
	}

	public String getSubHospitalUniqCode() {
		return this.subHospitalUniqCode;
	}
	public void setSubHospitalUniqCode(String subHospitalUniqCode) {
		this.subHospitalUniqCode = subHospitalUniqCode;
	}

}
