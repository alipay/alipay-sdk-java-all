package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-11-17 11:17:59
 */
public class ReigsterServiceInfo extends AlipayObject {

	private static final long serialVersionUID = 6544752994594169778L;

	/**
	 * 扩展信息
	 */
	@ApiField("ext_info")
	private String extInfo;

	/**
	 * 服务所在平台
	 */
	@ApiField("platform_code")
	private String platformCode;

	/**
	 * 币种符号
	 */
	@ApiField("pre_unit")
	private String preUnit;

	/**
	 * 服务价格
	 */
	@ApiField("price")
	private String price;

	/**
	 * 服务数量
	 */
	@ApiField("service_count")
	private Long serviceCount;

	/**
	 * 服务模式： IMAGE_INQUIRY ：图文问诊 PHONE_INQUIRY ：电话问诊
	 */
	@ApiField("service_mode")
	private String serviceMode;

	/**
	 * INQUIRY-在线问诊
	 */
	@ApiField("service_name")
	private String serviceName;

	/**
	 * 服务类型：INQUIRY-在线问诊
	 */
	@ApiField("service_type")
	private String serviceType;

	/**
	 * 服务链接
	 */
	@ApiField("service_url")
	private String serviceUrl;

	/**
	 * 单位：元
	 */
	@ApiField("unit")
	private String unit;

	public String getExtInfo() {
		return this.extInfo;
	}
	public void setExtInfo(String extInfo) {
		this.extInfo = extInfo;
	}

	public String getPlatformCode() {
		return this.platformCode;
	}
	public void setPlatformCode(String platformCode) {
		this.platformCode = platformCode;
	}

	public String getPreUnit() {
		return this.preUnit;
	}
	public void setPreUnit(String preUnit) {
		this.preUnit = preUnit;
	}

	public String getPrice() {
		return this.price;
	}
	public void setPrice(String price) {
		this.price = price;
	}

	public Long getServiceCount() {
		return this.serviceCount;
	}
	public void setServiceCount(Long serviceCount) {
		this.serviceCount = serviceCount;
	}

	public String getServiceMode() {
		return this.serviceMode;
	}
	public void setServiceMode(String serviceMode) {
		this.serviceMode = serviceMode;
	}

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

	public String getServiceUrl() {
		return this.serviceUrl;
	}
	public void setServiceUrl(String serviceUrl) {
		this.serviceUrl = serviceUrl;
	}

	public String getUnit() {
		return this.unit;
	}
	public void setUnit(String unit) {
		this.unit = unit;
	}

}
