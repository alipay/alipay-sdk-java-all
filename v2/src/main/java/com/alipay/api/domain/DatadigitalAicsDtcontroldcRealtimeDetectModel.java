package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 消息内容实时质检
 *
 * @author auto create
 * @since 1.0, 2026-11-20 10:48:57
 */
public class DatadigitalAicsDtcontroldcRealtimeDetectModel extends AlipayObject {

	private static final long serialVersionUID = 6544429649175848187L;

	/**
	 * agentid信息
	 */
	@ApiField("agent_id")
	private String agentId;

	/**
	 * 上下文信息
	 */
	@ApiField("context")
	private String context;

	/**
	 * 服务来源
	 */
	@ApiField("service_source")
	private String serviceSource;

	/**
	 * 租户信息
	 */
	@ApiField("tenant")
	private String tenant;

	/**
	 * 文本内容
	 */
	@ApiField("text")
	private String text;

	public String getAgentId() {
		return this.agentId;
	}
	public void setAgentId(String agentId) {
		this.agentId = agentId;
	}

	public String getContext() {
		return this.context;
	}
	public void setContext(String context) {
		this.context = context;
	}

	public String getServiceSource() {
		return this.serviceSource;
	}
	public void setServiceSource(String serviceSource) {
		this.serviceSource = serviceSource;
	}

	public String getTenant() {
		return this.tenant;
	}
	public void setTenant(String tenant) {
		this.tenant = tenant;
	}

	public String getText() {
		return this.text;
	}
	public void setText(String text) {
		this.text = text;
	}

}
