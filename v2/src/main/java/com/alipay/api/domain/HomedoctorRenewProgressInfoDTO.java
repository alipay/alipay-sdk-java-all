package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 转签进度节点（action=MODIFY_PROGRESS 时必传）
 *
 * @author auto create
 * @since 1.0, 2026-11-22 12:32:57
 */
public class HomedoctorRenewProgressInfoDTO extends AlipayObject {

	private static final long serialVersionUID = 8241897627184497613L;

	/**
	 * 新服务包ID，续约换包时传 当前字段已废弃(服务包可签约多个，请使用service_plan_list传入)
	 */
	@ApiField("new_service_plan_id")
	@Deprecated
	private String newServicePlanId;

	/**
	 * 新签约周期结束时间
	 */
	@ApiField("new_sign_end_date")
	private String newSignEndDate;

	/**
	 * 新签约周期开始时间
	 */
	@ApiField("new_sign_start_date")
	private String newSignStartDate;

	/**
	 * 拒绝原因
	 */
	@ApiField("reject_reason")
	private String rejectReason;

	/**
	 * null
	 */
	@ApiListField("service_plan_list")
	@ApiField("homedoctor_service_plan_d_t_o")
	private List<HomedoctorServicePlanDTO> servicePlanList;

	public String getNewServicePlanId() {
		return this.newServicePlanId;
	}
	public void setNewServicePlanId(String newServicePlanId) {
		this.newServicePlanId = newServicePlanId;
	}

	public String getNewSignEndDate() {
		return this.newSignEndDate;
	}
	public void setNewSignEndDate(String newSignEndDate) {
		this.newSignEndDate = newSignEndDate;
	}

	public String getNewSignStartDate() {
		return this.newSignStartDate;
	}
	public void setNewSignStartDate(String newSignStartDate) {
		this.newSignStartDate = newSignStartDate;
	}

	public String getRejectReason() {
		return this.rejectReason;
	}
	public void setRejectReason(String rejectReason) {
		this.rejectReason = rejectReason;
	}

	public List<HomedoctorServicePlanDTO> getServicePlanList() {
		return this.servicePlanList;
	}
	public void setServicePlanList(List<HomedoctorServicePlanDTO> servicePlanList) {
		this.servicePlanList = servicePlanList;
	}

}
