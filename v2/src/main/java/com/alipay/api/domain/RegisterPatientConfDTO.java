package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 挂号患者配置
 *
 * @author auto create
 * @since 1.0, 2026-11-20 18:44:54
 */
public class RegisterPatientConfDTO extends AlipayObject {

	private static final long serialVersionUID = 8276813429211297888L;

	/**
	 * 新增就诊人页面链接，由服务商挂号配置返回。
	 */
	@ApiField("add_patient_url")
	private String addPatientUrl;

	/**
	 * 是否需要查询就诊人信息：1-是，0-否。
	 */
	@ApiField("need_query_patient")
	private String needQueryPatient;

	/**
	 * 接诊人来源：1-内部，2-外部。由挂号初始化配置返回。
	 */
	@ApiField("patient_source")
	private String patientSource;

	public String getAddPatientUrl() {
		return this.addPatientUrl;
	}
	public void setAddPatientUrl(String addPatientUrl) {
		this.addPatientUrl = addPatientUrl;
	}

	public String getNeedQueryPatient() {
		return this.needQueryPatient;
	}
	public void setNeedQueryPatient(String needQueryPatient) {
		this.needQueryPatient = needQueryPatient;
	}

	public String getPatientSource() {
		return this.patientSource;
	}
	public void setPatientSource(String patientSource) {
		this.patientSource = patientSource;
	}

}
