package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 服务包数据传输对象
 *
 * @author auto create
 * @since 1.0, 2026-11-20 15:05:27
 */
public class HomedoctorServicePlanDTO extends AlipayObject {

	private static final long serialVersionUID = 2565333958621118283L;

	/**
	 * 费用（单位分；免费服务包返回0）
	 */
	@ApiField("fee")
	private String fee;

	/**
	 * 注意事项
	 */
	@ApiField("notice")
	private String notice;

	/**
	 * 签约周期，取值单位为年
	 */
	@ApiField("period")
	private String period;

	/**
	 * 服务内容描述
	 */
	@ApiField("service_desc")
	private String serviceDesc;

	/**
	 * 服务包唯一标识，由服务商系统分配
	 */
	@ApiField("service_plan_id")
	private String servicePlanId;

	/**
	 * 服务包名称
	 */
	@ApiField("service_plan_name")
	private String servicePlanName;

	public String getFee() {
		return this.fee;
	}
	public void setFee(String fee) {
		this.fee = fee;
	}

	public String getNotice() {
		return this.notice;
	}
	public void setNotice(String notice) {
		this.notice = notice;
	}

	public String getPeriod() {
		return this.period;
	}
	public void setPeriod(String period) {
		this.period = period;
	}

	public String getServiceDesc() {
		return this.serviceDesc;
	}
	public void setServiceDesc(String serviceDesc) {
		this.serviceDesc = serviceDesc;
	}

	public String getServicePlanId() {
		return this.servicePlanId;
	}
	public void setServicePlanId(String servicePlanId) {
		this.servicePlanId = servicePlanId;
	}

	public String getServicePlanName() {
		return this.servicePlanName;
	}
	public void setServicePlanName(String servicePlanName) {
		this.servicePlanName = servicePlanName;
	}

}
