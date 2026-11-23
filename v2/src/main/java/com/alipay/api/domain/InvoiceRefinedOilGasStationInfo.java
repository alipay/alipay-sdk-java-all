package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 成品油特定要素，仅适用于成品油蓝票
 *
 * @author auto create
 * @since 1.0, 2026-11-03 15:11:04
 */
public class InvoiceRefinedOilGasStationInfo extends AlipayObject {

	private static final long serialVersionUID = 2713466775114773597L;

	/**
	 * 加油枪号
	 */
	@ApiField("gas_gun_no")
	private String gasGunNo;

	/**
	 * 加油车辆车牌号码
	 */
	@ApiField("plate_no")
	private String plateNo;

	public String getGasGunNo() {
		return this.gasGunNo;
	}
	public void setGasGunNo(String gasGunNo) {
		this.gasGunNo = gasGunNo;
	}

	public String getPlateNo() {
		return this.plateNo;
	}
	public void setPlateNo(String plateNo) {
		this.plateNo = plateNo;
	}

}
