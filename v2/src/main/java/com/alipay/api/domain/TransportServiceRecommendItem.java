package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 服务推荐项
 *
 * @author auto create
 * @since 1.0, 2026-11-03 11:34:14
 */
public class TransportServiceRecommendItem extends AlipayObject {

	private static final long serialVersionUID = 5675276143169887287L;

	/**
	 * 服务展示名称
	 */
	@ApiField("service_name")
	private String serviceName;

	/**
	 * 服务类型，调用方据此选择服务
	 */
	@ApiField("service_type")
	private String serviceType;

	/**
	 * 服务模板ID
	 */
	@ApiField("template_id")
	private String templateId;

	/**
	 * 服务推荐值列表
	 */
	@ApiListField("value_list")
	@ApiField("transport_service_recommend_value")
	private List<TransportServiceRecommendValue> valueList;

	public String getServiceName() {
		return this.serviceName;
	}
	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	public String getServiceType() {
		return this.serviceType;
	}
	public void setServiceType(String serviceType) {
		this.serviceType = serviceType;
	}

	public String getTemplateId() {
		return this.templateId;
	}
	public void setTemplateId(String templateId) {
		this.templateId = templateId;
	}

	public List<TransportServiceRecommendValue> getValueList() {
		return this.valueList;
	}
	public void setValueList(List<TransportServiceRecommendValue> valueList) {
		this.valueList = valueList;
	}

}
