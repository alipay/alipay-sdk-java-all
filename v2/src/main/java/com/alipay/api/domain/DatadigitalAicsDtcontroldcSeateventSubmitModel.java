package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 坐席事件提交
 *
 * @author auto create
 * @since 1.0, 2026-11-20 10:48:56
 */
public class DatadigitalAicsDtcontroldcSeateventSubmitModel extends AlipayObject {

	private static final long serialVersionUID = 5559688287522685631L;

	/**
	 * 事件数据
	 */
	@ApiField("data")
	private String data;

	/**
	 * 环境id
	 */
	@ApiField("env_id")
	private String envId;

	/**
	 * 事件appid
	 */
	@ApiField("event_app_id")
	private String eventAppId;

	/**
	 * 时间戳毫秒
	 */
	@ApiField("event_timestamp")
	private String eventTimestamp;

	/**
	 * 事件 id
	 */
	@ApiField("id")
	private String id;

	/**
	 * 服务渠道
	 */
	@ApiField("service_channel")
	private String serviceChannel;

	/**
	 * 来源
	 */
	@ApiField("source")
	private String source;

	/**
	 * 租户id
	 */
	@ApiField("tnt_inst_id")
	private String tntInstId;

	/**
	 * 事件类型
	 */
	@ApiField("type")
	private String type;

	public String getData() {
		return this.data;
	}
	public void setData(String data) {
		this.data = data;
	}

	public String getEnvId() {
		return this.envId;
	}
	public void setEnvId(String envId) {
		this.envId = envId;
	}

	public String getEventAppId() {
		return this.eventAppId;
	}
	public void setEventAppId(String eventAppId) {
		this.eventAppId = eventAppId;
	}

	public String getEventTimestamp() {
		return this.eventTimestamp;
	}
	public void setEventTimestamp(String eventTimestamp) {
		this.eventTimestamp = eventTimestamp;
	}

	public String getId() {
		return this.id;
	}
	public void setId(String id) {
		this.id = id;
	}

	public String getServiceChannel() {
		return this.serviceChannel;
	}
	public void setServiceChannel(String serviceChannel) {
		this.serviceChannel = serviceChannel;
	}

	public String getSource() {
		return this.source;
	}
	public void setSource(String source) {
		this.source = source;
	}

	public String getTntInstId() {
		return this.tntInstId;
	}
	public void setTntInstId(String tntInstId) {
		this.tntInstId = tntInstId;
	}

	public String getType() {
		return this.type;
	}
	public void setType(String type) {
		this.type = type;
	}

}
