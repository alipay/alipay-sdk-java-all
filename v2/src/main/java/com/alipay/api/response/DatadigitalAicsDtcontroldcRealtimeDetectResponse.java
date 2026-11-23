package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.HittedRule;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: datadigital.aics.dtcontroldc.realtime.detect response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-20 10:48:57
 */
public class DatadigitalAicsDtcontroldcRealtimeDetectResponse extends AlipayResponse {

	private static final long serialVersionUID = 8186226493176344988L;

	/** 
	 * 业务编码
	 */
	@ApiField("biz_code")
	private String bizCode;

	/** 
	 * 结果状态
	 */
	@ApiField("biz_success")
	private Boolean bizSuccess;

	/** 
	 * token信息
	 */
	@ApiField("biz_token")
	private String bizToken;

	/** 
	 * null
	 */
	@ApiListField("hitted_rule_list")
	@ApiField("hitted_rule")
	private List<HittedRule> hittedRuleList;

	/** 
	 * 消息内容
	 */
	@ApiField("message")
	private String message;

	public void setBizCode(String bizCode) {
		this.bizCode = bizCode;
	}
	public String getBizCode( ) {
		return this.bizCode;
	}

	public void setBizSuccess(Boolean bizSuccess) {
		this.bizSuccess = bizSuccess;
	}
	public Boolean getBizSuccess( ) {
		return this.bizSuccess;
	}

	public void setBizToken(String bizToken) {
		this.bizToken = bizToken;
	}
	public String getBizToken( ) {
		return this.bizToken;
	}

	public void setHittedRuleList(List<HittedRule> hittedRuleList) {
		this.hittedRuleList = hittedRuleList;
	}
	public List<HittedRule> getHittedRuleList( ) {
		return this.hittedRuleList;
	}

	public void setMessage(String message) {
		this.message = message;
	}
	public String getMessage( ) {
		return this.message;
	}

}
