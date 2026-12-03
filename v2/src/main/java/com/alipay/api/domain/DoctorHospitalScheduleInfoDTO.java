package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 医院排班列表
 *
 * @author auto create
 * @since 1.0, 2026-11-30 15:44:21
 */
public class DoctorHospitalScheduleInfoDTO extends AlipayObject {

	private static final long serialVersionUID = 7382722543962879551L;

	/**
	 * 医院等级,三甲：THIRD_CLASS，三级：THREE_LEVEL，二级：SECOND_LEVEL，一级：FIRST_LEVEL，社区卫生服务中心：HEALTH_CENTER，其他：OTHER
	 */
	@ApiField("hospital_level")
	private String hospitalLevel;

	/**
	 * 医院原始名称
	 */
	@ApiField("hospital_name")
	private String hospitalName;

	/**
	 * 医院性质，民营 公立
	 */
	@ApiField("hospital_type")
	private String hospitalType;

	/**
	 * main_hos_uniq_code
	 */
	@ApiField("main_hos_uniq_code")
	private String mainHosUniqCode;

	/**
	 * isv优先级排序
	 */
	@ApiField("order")
	private Long order;

	/**
	 * 院区排班列表
	 */
	@ApiListField("sub_hospital_register_info_list")
	@ApiField("doctor_hospital_campus_schedule_detail_d_t_o")
	private List<DoctorHospitalCampusScheduleDetailDTO> subHospitalRegisterInfoList;

	public String getHospitalLevel() {
		return this.hospitalLevel;
	}
	public void setHospitalLevel(String hospitalLevel) {
		this.hospitalLevel = hospitalLevel;
	}

	public String getHospitalName() {
		return this.hospitalName;
	}
	public void setHospitalName(String hospitalName) {
		this.hospitalName = hospitalName;
	}

	public String getHospitalType() {
		return this.hospitalType;
	}
	public void setHospitalType(String hospitalType) {
		this.hospitalType = hospitalType;
	}

	public String getMainHosUniqCode() {
		return this.mainHosUniqCode;
	}
	public void setMainHosUniqCode(String mainHosUniqCode) {
		this.mainHosUniqCode = mainHosUniqCode;
	}

	public Long getOrder() {
		return this.order;
	}
	public void setOrder(Long order) {
		this.order = order;
	}

	public List<DoctorHospitalCampusScheduleDetailDTO> getSubHospitalRegisterInfoList() {
		return this.subHospitalRegisterInfoList;
	}
	public void setSubHospitalRegisterInfoList(List<DoctorHospitalCampusScheduleDetailDTO> subHospitalRegisterInfoList) {
		this.subHospitalRegisterInfoList = subHospitalRegisterInfoList;
	}

}
