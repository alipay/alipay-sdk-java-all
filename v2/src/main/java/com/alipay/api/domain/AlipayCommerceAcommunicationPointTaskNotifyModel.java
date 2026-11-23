package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 任务状态回传
 *
 * @author auto create
 * @since 1.0, 2026-11-17 14:18:03
 */
public class AlipayCommerceAcommunicationPointTaskNotifyModel extends AlipayObject {

	private static final long serialVersionUID = 4879786773434348879L;

	/**
	 * 夺宝任务渠道来源
	 */
	@ApiField("chinfo")
	private String chinfo;

	/**
	 * 幂等ID
	 */
	@ApiField("idp_biz_no")
	private String idpBizNo;

	/**
	 * 支付宝用户ID
	 */
	@ApiField("open_id")
	private String openId;

	/**
	 * 订单号
	 */
	@ApiField("order_no")
	private String orderNo;

	/**
	 * 场景值
	 */
	@ApiField("scene")
	private String scene;

	/**
	 * TELECOM_SMALL 场景：表示面额，传正整数 10、20、30；
夺宝场景：表示奖励数量，单位为个，传正整数
	 */
	@ApiField("task_value")
	private String taskValue;

	/**
	 * 支付宝用户ID
	 */
	@ApiField("user_id")
	private String userId;

	public String getChinfo() {
		return this.chinfo;
	}
	public void setChinfo(String chinfo) {
		this.chinfo = chinfo;
	}

	public String getIdpBizNo() {
		return this.idpBizNo;
	}
	public void setIdpBizNo(String idpBizNo) {
		this.idpBizNo = idpBizNo;
	}

	public String getOpenId() {
		return this.openId;
	}
	public void setOpenId(String openId) {
		this.openId = openId;
	}

	public String getOrderNo() {
		return this.orderNo;
	}
	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}

	public String getScene() {
		return this.scene;
	}
	public void setScene(String scene) {
		this.scene = scene;
	}

	public String getTaskValue() {
		return this.taskValue;
	}
	public void setTaskValue(String taskValue) {
		this.taskValue = taskValue;
	}

	public String getUserId() {
		return this.userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}

}
