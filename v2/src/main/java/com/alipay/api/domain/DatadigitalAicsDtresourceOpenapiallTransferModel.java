package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 星云资源服务查询接口
 *
 * @author auto create
 * @since 1.0, 2026-11-20 10:48:51
 */
public class DatadigitalAicsDtresourceOpenapiallTransferModel extends AlipayObject {

	private static final long serialVersionUID = 3663217344481632664L;

	/**
	 * 服务功能
	 */
	@ApiField("action")
	private String action;

	/**
	 * 请求参数
	 */
	@ApiField("params")
	private String params;

	/**
	 * 租户id
	 */
	@ApiField("tnt_inst_id")
	private String tntInstId;

	/**
	 * 用户id
	 */
	@ApiField("ur_id")
	private String urId;

	public String getAction() {
		return this.action;
	}
	public void setAction(String action) {
		this.action = action;
	}

	public String getParams() {
		return this.params;
	}
	public void setParams(String params) {
		this.params = params;
	}

	public String getTntInstId() {
		return this.tntInstId;
	}
	public void setTntInstId(String tntInstId) {
		this.tntInstId = tntInstId;
	}

	public String getUrId() {
		return this.urId;
	}
	public void setUrId(String urId) {
		this.urId = urId;
	}

}
