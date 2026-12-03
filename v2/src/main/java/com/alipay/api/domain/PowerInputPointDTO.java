package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-11-23 10:23:01
 */
public class PowerInputPointDTO extends AlipayObject {

	private static final long serialVersionUID = 7846279694823616277L;

	/**
	 * 实发功率数据对应的时间点。
	 */
	@ApiField("data_time")
	private String dataTime;

	/**
	 * 实发功率值，单位MW，以十进制字符串返回。
	 */
	@ApiField("value")
	private String value;

	public String getDataTime() {
		return this.dataTime;
	}
	public void setDataTime(String dataTime) {
		this.dataTime = dataTime;
	}

	public String getValue() {
		return this.value;
	}
	public void setValue(String value) {
		this.value = value;
	}

}
