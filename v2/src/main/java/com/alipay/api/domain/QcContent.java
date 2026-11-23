package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 质检内容
 *
 * @author auto create
 * @since 1.0, 2026-11-20 10:48:58
 */
public class QcContent extends AlipayObject {

	private static final long serialVersionUID = 3548375764779643253L;

	/**
	 * 数据内容
	 */
	@ApiField("data")
	private String data;

	/**
	 * 数据类型
	 */
	@ApiField("data_type")
	private String dataType;

	/**
	 * 扩展参数
	 */
	@ApiField("ext_params")
	private String extParams;

	public String getData() {
		return this.data;
	}
	public void setData(String data) {
		this.data = data;
	}

	public String getDataType() {
		return this.dataType;
	}
	public void setDataType(String dataType) {
		this.dataType = dataType;
	}

	public String getExtParams() {
		return this.extParams;
	}
	public void setExtParams(String extParams) {
		this.extParams = extParams;
	}

}
