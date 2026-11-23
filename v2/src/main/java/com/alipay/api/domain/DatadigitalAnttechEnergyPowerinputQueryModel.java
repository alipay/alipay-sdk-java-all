package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 场站实发功率查询
 *
 * @author auto create
 * @since 1.0, 2026-11-23 10:23:01
 */
public class DatadigitalAnttechEnergyPowerinputQueryModel extends AlipayObject {

	private static final long serialVersionUID = 7516836167992953227L;

	/**
	 * 蚂蚁数科服务产品码，找蚂蚁数科运营同学获取
	 */
	@ApiField("agreement_code")
	private String agreementCode;

	/**
	 * 查询结束日期，格式yyyy-MM-dd，不早于开始日期。
	 */
	@ApiField("end_date")
	private String endDate;

	/**
	 * 标准化场站编码。单次查询一个场站。
	 */
	@ApiField("object_code")
	private String objectCode;

	/**
	 * 请求唯一标识
	 */
	@ApiField("request_id")
	private String requestId;

	/**
	 * 查询开始日期，格式yyyy-MM-dd。日期范围为1至31天，包含起止日期。
	 */
	@ApiField("start_date")
	private String startDate;

	/**
	 * 目标客户的对外编码。省略时查询调用方自身数据；跨客户查询时填写已授权客户编码。
	 */
	@ApiField("target_customer_code")
	private String targetCustomerCode;

	public String getAgreementCode() {
		return this.agreementCode;
	}
	public void setAgreementCode(String agreementCode) {
		this.agreementCode = agreementCode;
	}

	public String getEndDate() {
		return this.endDate;
	}
	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

	public String getObjectCode() {
		return this.objectCode;
	}
	public void setObjectCode(String objectCode) {
		this.objectCode = objectCode;
	}

	public String getRequestId() {
		return this.requestId;
	}
	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}

	public String getStartDate() {
		return this.startDate;
	}
	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}

	public String getTargetCustomerCode() {
		return this.targetCustomerCode;
	}
	public void setTargetCustomerCode(String targetCustomerCode) {
		this.targetCustomerCode = targetCustomerCode;
	}

}
