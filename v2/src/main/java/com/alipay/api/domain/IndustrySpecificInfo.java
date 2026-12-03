package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 行业特定要素
 *
 * @author auto create
 * @since 1.0, 2026-11-03 14:57:59
 */
public class IndustrySpecificInfo extends AlipayObject {

	private static final long serialVersionUID = 8776349873416868168L;

	/**
	 * null
	 */
	@ApiListField("gas_station_list")
	@ApiField("invoice_gas_station_info_d_t_o")
	private List<InvoiceGasStationInfoDTO> gasStationList;

	public List<InvoiceGasStationInfoDTO> getGasStationList() {
		return this.gasStationList;
	}
	public void setGasStationList(List<InvoiceGasStationInfoDTO> gasStationList) {
		this.gasStationList = gasStationList;
	}

}
