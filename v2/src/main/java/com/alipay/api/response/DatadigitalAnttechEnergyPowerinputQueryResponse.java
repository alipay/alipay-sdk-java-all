package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.PowerInputPointDTO;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: datadigital.anttech.energy.powerinput.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-23 10:23:01
 */
public class DatadigitalAnttechEnergyPowerinputQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 8114497835597756457L;

	/** 
	 * null
	 */
	@ApiListField("data_list")
	@ApiField("power_input_point_d_t_o")
	private List<PowerInputPointDTO> dataList;

	/** 
	 * 请求唯一标识，与入参一致。
	 */
	@ApiField("request_id")
	private String requestId;

	public void setDataList(List<PowerInputPointDTO> dataList) {
		this.dataList = dataList;
	}
	public List<PowerInputPointDTO> getDataList( ) {
		return this.dataList;
	}

	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}
	public String getRequestId( ) {
		return this.requestId;
	}

}
