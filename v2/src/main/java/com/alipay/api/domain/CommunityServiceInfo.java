package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 小区服务信息，测试版本
 *
 * @author auto create
 * @since 1.0, 2026-11-12 21:41:14
 */
public class CommunityServiceInfo extends AlipayObject {

	private static final long serialVersionUID = 6147355344941784492L;

	/**
	 * 预缴开关
	 */
	@ApiField("prepay_enabled")
	private Boolean prepayEnabled;

	/**
	 * 服务类型
"THIRD_PARTY_COMMUNITY_JIAOFEI", "THIRD_PARTY","物业缴费"
"CENTRAL_SCAN_CODE_PASS", "SCAN_CODE_PASS","扫码通行联动门禁"
"OPEN_SESAME", "SCAN_CODE_PASS","扫码通行无门禁"
"H5_SCAN_CODE_PASS", "SCAN_CODE_PASS","扫码通行内部H5模式"
	 */
	@ApiField("service_type")
	private String serviceType;

	/**
	 * 服务状态
"WAIT_BIND_METERIAL", "待物业小区关系材料上传"
"WAIT_BIND_AUDIT", "待小二审核状态"
"WAIT_ONLINE_REQUEST", "待ISV申请上线"
"WAIT_ONLINE_AUDIT", "待小二审核上线"
"ONLINE", "上线"
"ONLINE_AUDIT_REJECT", "上线拒绝"
	 */
	@ApiField("status")
	private String status;

	public Boolean getPrepayEnabled() {
		return this.prepayEnabled;
	}
	public void setPrepayEnabled(Boolean prepayEnabled) {
		this.prepayEnabled = prepayEnabled;
	}

	public String getServiceType() {
		return this.serviceType;
	}
	public void setServiceType(String serviceType) {
		this.serviceType = serviceType;
	}

	public String getStatus() {
		return this.status;
	}
	public void setStatus(String status) {
		this.status = status;
	}

}
