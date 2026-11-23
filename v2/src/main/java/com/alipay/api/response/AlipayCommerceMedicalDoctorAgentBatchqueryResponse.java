package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.DoctorAgentInfo;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.medical.doctor.agent.batchquery response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-19 11:28:03
 */
public class AlipayCommerceMedicalDoctorAgentBatchqueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 3824856883245676341L;

	/** 
	 * null
	 */
	@ApiListField("agent_info_list")
	@ApiField("doctor_agent_info")
	private List<DoctorAgentInfo> agentInfoList;

	public void setAgentInfoList(List<DoctorAgentInfo> agentInfoList) {
		this.agentInfoList = agentInfoList;
	}
	public List<DoctorAgentInfo> getAgentInfoList( ) {
		return this.agentInfoList;
	}

}
