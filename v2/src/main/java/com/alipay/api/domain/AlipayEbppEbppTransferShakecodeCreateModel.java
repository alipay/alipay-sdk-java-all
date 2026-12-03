package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 转供缴费生成吱口令
 *
 * @author auto create
 * @since 1.0, 2026-11-30 11:43:06
 */
public class AlipayEbppEbppTransferShakecodeCreateModel extends AlipayObject {

	private static final long serialVersionUID = 2735144762414476322L;

	/**
	 * 绑定值
	 */
	@ApiField("bind_value")
	private String bindValue;

	/**
	 * 渠道参数
	 */
	@ApiField("ch_info")
	private String chInfo;

	/**
	 * 服务商编码
	 */
	@ApiField("isv_code")
	private String isvCode;

	/**
	 * 查询值
	 */
	@ApiField("query_value")
	private String queryValue;

	public String getBindValue() {
		return this.bindValue;
	}
	public void setBindValue(String bindValue) {
		this.bindValue = bindValue;
	}

	public String getChInfo() {
		return this.chInfo;
	}
	public void setChInfo(String chInfo) {
		this.chInfo = chInfo;
	}

	public String getIsvCode() {
		return this.isvCode;
	}
	public void setIsvCode(String isvCode) {
		this.isvCode = isvCode;
	}

	public String getQueryValue() {
		return this.queryValue;
	}
	public void setQueryValue(String queryValue) {
		this.queryValue = queryValue;
	}

}
