package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.DeployShift;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: datadigital.aics.dtdeploy.shift.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-20 10:53:00
 */
public class DatadigitalAicsDtdeployShiftQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 1639574665698784336L;

	/** 
	 * null
	 */
	@ApiListField("data")
	@ApiField("deploy_shift")
	private List<DeployShift> data;

	public void setData(List<DeployShift> data) {
		this.data = data;
	}
	public List<DeployShift> getData( ) {
		return this.data;
	}

}
