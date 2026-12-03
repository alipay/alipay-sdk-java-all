package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-11-05 10:53:01
 */
public class KLineFailureOpenApiDTO extends AlipayObject {

	private static final long serialVersionUID = 7556231121387679518L;

	/**
	 * 批量查询中当前symbol对应的局部失败类型，非整次接口调用的错误码。SYMBOL_NOT_FOUND表示该标的不存在，不重试；UPSTREAM_ERROR表示该标的下游查询异常，可有限重试。未知值按可有限重试处理；旧响应可能不返回。请求级异常使用平台统一错误码。
	 */
	@ApiField("failure_type")
	private String failureType;

	/**
	 * 批量查询中当前symbol对应的局部失败诊断说明，仅描述该证券的查询结果，不表示整次接口调用失败；成功证券仍在data返回。该文本仅供诊断，重试决策以同条failure_type为准；请求级异常使用平台统一错误码。
	 */
	@ApiField("reason")
	private String reason;

	/**
	 * 查询失败的证券代码
	 */
	@ApiField("symbol")
	private String symbol;

	public String getFailureType() {
		return this.failureType;
	}
	public void setFailureType(String failureType) {
		this.failureType = failureType;
	}

	public String getReason() {
		return this.reason;
	}
	public void setReason(String reason) {
		this.reason = reason;
	}

	public String getSymbol() {
		return this.symbol;
	}
	public void setSymbol(String symbol) {
		this.symbol = symbol;
	}

}
