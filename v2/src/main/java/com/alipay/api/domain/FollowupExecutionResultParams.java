package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 本次通话的结果结构；没有结果时返回空对象。返回值字段以业务线下对齐为准
示例值: {
  "taskState": "FINISHED",
  "resultName": "确认可以结算",
  "resultValue": "确认可以结算",
  "endReason": "确认可以结算",
  "summary": "雇主任逢龙对10月28日汪明昌机械厂普工任务结算沟通中明确回答\"可以啊\"，表示方便在快马APP上操作结算，未表示拒绝、无法结算、要求改约或转人工，按业务口径判定为\"确认可以结算\"，当日结算。",
  "confidence": "0.95",
  "needsHandoff": "false",
  "keyInformation": "{\"is_today_pay\":\"当日结算\"}"
}
 *
 * @author auto create
 * @since 1.0, 2026-12-16 16:23:03
 */
public class FollowupExecutionResultParams extends AlipayObject {

	private static final long serialVersionUID = 3172959464571181162L;

	/**
	 * 具体见产品线下定义的字段 当前字段已废弃(线下实际字段产品线下提供)
	 */
	@ApiField("params_data")
	@Deprecated
	private String paramsData;

	public String getParamsData() {
		return this.paramsData;
	}
	public void setParamsData(String paramsData) {
		this.paramsData = paramsData;
	}

}
