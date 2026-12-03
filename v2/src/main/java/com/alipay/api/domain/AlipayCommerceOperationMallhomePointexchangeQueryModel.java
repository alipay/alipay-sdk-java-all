package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 商综积分兑换结果查询
 *
 * @author auto create
 * @since 1.0, 2026-11-24 13:42:59
 */
public class AlipayCommerceOperationMallhomePointexchangeQueryModel extends AlipayObject {

	private static final long serialVersionUID = 7114335814272191447L;

	/**
	 * 兑换单号，格式为2位数字加30位小写十六进制；与out_biz_no至少填写一项，同时传入必须匹配同一原单。
	 */
	@ApiField("exchange_order_id")
	private String exchangeOrderId;

	/**
	 * 商户已验证的11位大陆手机号，与open_id必须且只能填写一项；服务端取手机号查询到的首个UID。示例为合成号码。
	 */
	@ApiField("mobile_phone")
	private String mobilePhone;

	/**
	 * 调用应用APPID维度下的支付宝用户OpenID，由该应用的支付宝用户授权链路获取。与mobile_phone必须且只能填写一项；网关转换为内部user_id后交由业务系统处理。
	 */
	@ApiField("open_id")
	private String openId;

	/**
	 * 原兑换请求的商户原单号，仅允许查询当前调用方原单；与exchange_order_id至少填写一项，同时传入必须匹配。
	 */
	@ApiField("out_biz_no")
	private String outBizNo;

	/**
	 * 由网关将open_id转换得到的16位用户ID；商户请传open_id，内部使用user_id定位领奖用户。
	 */
	@ApiField("user_id")
	private String userId;

	public String getExchangeOrderId() {
		return this.exchangeOrderId;
	}
	public void setExchangeOrderId(String exchangeOrderId) {
		this.exchangeOrderId = exchangeOrderId;
	}

	public String getMobilePhone() {
		return this.mobilePhone;
	}
	public void setMobilePhone(String mobilePhone) {
		this.mobilePhone = mobilePhone;
	}

	public String getOpenId() {
		return this.openId;
	}
	public void setOpenId(String openId) {
		this.openId = openId;
	}

	public String getOutBizNo() {
		return this.outBizNo;
	}
	public void setOutBizNo(String outBizNo) {
		this.outBizNo = outBizNo;
	}

	public String getUserId() {
		return this.userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}

}
