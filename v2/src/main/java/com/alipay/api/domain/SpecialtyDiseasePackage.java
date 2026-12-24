package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-12-18 14:33:04
 */
public class SpecialtyDiseasePackage extends AlipayObject {

	private static final long serialVersionUID = 5334343112143147493L;

	/**
	 * 交付方式
	 */
	@ApiField("delivery_method")
	private String deliveryMethod;

	/**
	 * 医生团队ID
	 */
	@ApiField("doctor_team_id")
	private String doctorTeamId;

	/**
	 * 履约有效天数
	 */
	@ApiField("fulfillment_valid_days")
	private Long fulfillmentValidDays;

	/**
	 * null
	 */
	@ApiListField("items")
	@ApiField("right_info")
	private List<RightInfo> items;

	/**
	 * 领衔医生Id
	 */
	@ApiField("lead_doctor_id")
	private String leadDoctorId;

	/**
	 * 服务包订单状态
	 */
	@ApiField("order_status")
	private Long orderStatus;

	/**
	 * 包信息
	 */
	@ApiField("pkg_info")
	private String pkgInfo;

	/**
	 * 服务包描述
	 */
	@ApiField("service_package_desc")
	private String servicePackageDesc;

	/**
	 * 服务包Id
	 */
	@ApiField("service_package_id")
	private String servicePackageId;

	/**
	 * 服务包名称，长度1-200
	 */
	@ApiField("service_package_name")
	private String servicePackageName;

	/**
	 * 服务包价格(分)
	 */
	@ApiField("service_package_price")
	private Long servicePackagePrice;

	public String getDeliveryMethod() {
		return this.deliveryMethod;
	}
	public void setDeliveryMethod(String deliveryMethod) {
		this.deliveryMethod = deliveryMethod;
	}

	public String getDoctorTeamId() {
		return this.doctorTeamId;
	}
	public void setDoctorTeamId(String doctorTeamId) {
		this.doctorTeamId = doctorTeamId;
	}

	public Long getFulfillmentValidDays() {
		return this.fulfillmentValidDays;
	}
	public void setFulfillmentValidDays(Long fulfillmentValidDays) {
		this.fulfillmentValidDays = fulfillmentValidDays;
	}

	public List<RightInfo> getItems() {
		return this.items;
	}
	public void setItems(List<RightInfo> items) {
		this.items = items;
	}

	public String getLeadDoctorId() {
		return this.leadDoctorId;
	}
	public void setLeadDoctorId(String leadDoctorId) {
		this.leadDoctorId = leadDoctorId;
	}

	public Long getOrderStatus() {
		return this.orderStatus;
	}
	public void setOrderStatus(Long orderStatus) {
		this.orderStatus = orderStatus;
	}

	public String getPkgInfo() {
		return this.pkgInfo;
	}
	public void setPkgInfo(String pkgInfo) {
		this.pkgInfo = pkgInfo;
	}

	public String getServicePackageDesc() {
		return this.servicePackageDesc;
	}
	public void setServicePackageDesc(String servicePackageDesc) {
		this.servicePackageDesc = servicePackageDesc;
	}

	public String getServicePackageId() {
		return this.servicePackageId;
	}
	public void setServicePackageId(String servicePackageId) {
		this.servicePackageId = servicePackageId;
	}

	public String getServicePackageName() {
		return this.servicePackageName;
	}
	public void setServicePackageName(String servicePackageName) {
		this.servicePackageName = servicePackageName;
	}

	public Long getServicePackagePrice() {
		return this.servicePackagePrice;
	}
	public void setServicePackagePrice(Long servicePackagePrice) {
		this.servicePackagePrice = servicePackagePrice;
	}

}
