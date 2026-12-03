package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.SubsidyActivityInfo;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.medical.patientsignin.subsidy.batchquery response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-27 17:33:02
 */
public class AlipayCommerceMedicalPatientsigninSubsidyBatchqueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 8281774143555624777L;

	/** 
	 * null
	 */
	@ApiListField("subsidy_activity_infos")
	@ApiField("subsidy_activity_info")
	private List<SubsidyActivityInfo> subsidyActivityInfos;

	public void setSubsidyActivityInfos(List<SubsidyActivityInfo> subsidyActivityInfos) {
		this.subsidyActivityInfos = subsidyActivityInfos;
	}
	public List<SubsidyActivityInfo> getSubsidyActivityInfos( ) {
		return this.subsidyActivityInfos;
	}

}
