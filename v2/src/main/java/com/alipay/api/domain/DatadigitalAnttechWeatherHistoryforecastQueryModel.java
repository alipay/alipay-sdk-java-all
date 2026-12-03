package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 查询历史天气预测数据结果
 *
 * @author auto create
 * @since 1.0, 2026-10-28 20:15:02
 */
public class DatadigitalAnttechWeatherHistoryforecastQueryModel extends AlipayObject {

	private static final long serialVersionUID = 6135982952477788997L;

	/**
	 * 已签约天气产品的合约编码，须与当前调用应用匹配。
	 */
	@ApiField("agreement_code")
	private String agreementCode;

	/**
	 * 提交历史预测查询时使用的原请求ID，按当前合约查询对应结果。
	 */
	@ApiField("request_id")
	private String requestId;

	public String getAgreementCode() {
		return this.agreementCode;
	}
	public void setAgreementCode(String agreementCode) {
		this.agreementCode = agreementCode;
	}

	public String getRequestId() {
		return this.requestId;
	}
	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}

}
