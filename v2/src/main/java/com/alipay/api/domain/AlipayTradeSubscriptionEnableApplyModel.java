package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 订阅功能开通申请接口
 *
 * @author auto create
 * @since 1.0, 2026-12-01 14:13:05
 */
public class AlipayTradeSubscriptionEnableApplyModel extends AlipayObject {

	private static final long serialVersionUID = 1698625975475775294L;

	/**
	 * 操作对象
	 */
	@ApiField("operate_object")
	private OperateObject operateObject;

	/**
	 * 操作类型
	 */
	@ApiField("operate_type")
	private String operateType;

	/**
	 * 平台生成的外部流水号，用于幂等控制
	 */
	@ApiField("out_request_no")
	private String outRequestNo;

	/**
	 * 申请绝对超时时间，timeout_express二选一或者全部不填，默认1天有效期。   该时间标记当前链接允许被二级商户确认的截止时间。二级商户确认后，审核时间则不受该截止时间的限制。
	 */
	@ApiField("time_expire")
	private String timeExpire;

	/**
	 * 申请相对超时时间，支持 m、h、d，例如 15m、2h、1d。time_expire二选一或者全部不填，默认1天有效期。   该时间标记当前链接允许被二级商户确认的截止时间。二级商户确认后，审核时间则不受该截止时间的限制。
	 */
	@ApiField("timeout_express")
	private String timeoutExpress;

	public OperateObject getOperateObject() {
		return this.operateObject;
	}
	public void setOperateObject(OperateObject operateObject) {
		this.operateObject = operateObject;
	}

	public String getOperateType() {
		return this.operateType;
	}
	public void setOperateType(String operateType) {
		this.operateType = operateType;
	}

	public String getOutRequestNo() {
		return this.outRequestNo;
	}
	public void setOutRequestNo(String outRequestNo) {
		this.outRequestNo = outRequestNo;
	}

	public String getTimeExpire() {
		return this.timeExpire;
	}
	public void setTimeExpire(String timeExpire) {
		this.timeExpire = timeExpire;
	}

	public String getTimeoutExpress() {
		return this.timeoutExpress;
	}
	public void setTimeoutExpress(String timeoutExpress) {
		this.timeoutExpress = timeoutExpress;
	}

}
