package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 医生智能体信息批量查询接口
 *
 * @author auto create
 * @since 1.0, 2026-11-19 11:28:03
 */
public class AlipayCommerceMedicalDoctorAgentBatchqueryModel extends AlipayObject {

	private static final long serialVersionUID = 6612713932562327766L;

	/**
	 * null
	 */
	@ApiListField("doctor_id_list")
	@ApiField("string")
	private List<String> doctorIdList;

	public List<String> getDoctorIdList() {
		return this.doctorIdList;
	}
	public void setDoctorIdList(List<String> doctorIdList) {
		this.doctorIdList = doctorIdList;
	}

}
