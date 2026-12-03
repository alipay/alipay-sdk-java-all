package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 身份证识别结果查询
 *
 * @author auto create
 * @since 1.0, 2026-11-06 10:33:00
 */
public class AnttechMorseMarketingIdcardRecognizeQueryModel extends AlipayObject {

	private static final long serialVersionUID = 5735862528996762457L;

	/**
	 * 质检请求唯一标识，与质检接口传入的 request_id 一致；(appId, request_id) 唯一定位一条识别记录。无强制长度校验，建议 ≤64 字符。
	 */
	@ApiField("request_id")
	private String requestId;

	public String getRequestId() {
		return this.requestId;
	}
	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}

}
