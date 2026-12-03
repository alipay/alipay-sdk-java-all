package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 员工信息同步
 *
 * @author auto create
 * @since 1.0, 2026-11-25 21:20:20
 */
public class AlipayDigitalmgmtEmbenefitMasterdataEmployeeSyncModel extends AlipayObject {

	private static final long serialVersionUID = 4412259767121432589L;

	/**
	 * 支付宝的openId
	 */
	@ApiField("alipay_open_id")
	private String alipayOpenId;

	/**
	 * 供应商接口标识
	 */
	@ApiField("api_key")
	private String apiKey;

	/**
	 * 是否开启自动认证。true：开启自动认证，false：不开启
	 */
	@ApiField("auto_authenticate")
	private Boolean autoAuthenticate;

	/**
	 * null
	 */
	@ApiListField("data_list")
	@ApiField("employee_data_item")
	private List<EmployeeDataItem> dataList;

	/**
	 * 教师：TEACHER
学生：STUDENT
	 */
	@ApiField("identity_type")
	private String identityType;

	/**
	 * 钉钉的uniqueid 或者 支付宝的userid
	 */
	@ApiField("login_id")
	private String loginId;

	public String getAlipayOpenId() {
		return this.alipayOpenId;
	}
	public void setAlipayOpenId(String alipayOpenId) {
		this.alipayOpenId = alipayOpenId;
	}

	public String getApiKey() {
		return this.apiKey;
	}
	public void setApiKey(String apiKey) {
		this.apiKey = apiKey;
	}

	public Boolean getAutoAuthenticate() {
		return this.autoAuthenticate;
	}
	public void setAutoAuthenticate(Boolean autoAuthenticate) {
		this.autoAuthenticate = autoAuthenticate;
	}

	public List<EmployeeDataItem> getDataList() {
		return this.dataList;
	}
	public void setDataList(List<EmployeeDataItem> dataList) {
		this.dataList = dataList;
	}

	public String getIdentityType() {
		return this.identityType;
	}
	public void setIdentityType(String identityType) {
		this.identityType = identityType;
	}

	public String getLoginId() {
		return this.loginId;
	}
	public void setLoginId(String loginId) {
		this.loginId = loginId;
	}

}
