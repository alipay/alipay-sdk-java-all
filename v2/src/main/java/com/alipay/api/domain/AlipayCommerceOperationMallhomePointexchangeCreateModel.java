package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 商综积分兑换发奖
 *
 * @author auto create
 * @since 1.0, 2026-11-23 13:57:59
 */
public class AlipayCommerceOperationMallhomePointexchangeCreateModel extends AlipayObject {

	private static final long serialVersionUID = 4313422941535592457L;

	/**
	 * 兑换活动配置schemeId，仅允许字母、数字、下划线及连字符。
	 */
	@ApiField("activity_id")
	private String activityId;

	/**
	 * 商圈ID，须属于调用方授权及活动允许范围。
	 */
	@ApiField("mall_id")
	private String mallId;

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
	 * 商户原单号，同调用方唯一、大小写敏感，仅允许非空白可打印ASCII；重试必须保持用户及业务参数不变。
	 */
	@ApiField("out_biz_no")
	private String outBizNo;

	/**
	 * 活动内允许兑换的奖品PZ ID，CP由服务端配置确定。
	 */
	@ApiField("prize_id")
	private String prizeId;

	/**
	 * 来源端，WECHAT、ALIPAY、OTHER或UNKNOWN；仅用于统计，不用于鉴权。
	 */
	@ApiField("source")
	private String source;

	/**
	 * 由网关将open_id转换得到的16位用户ID；商户请传open_id，内部使用user_id定位领奖用户。
	 */
	@ApiField("user_id")
	private String userId;

	public String getActivityId() {
		return this.activityId;
	}
	public void setActivityId(String activityId) {
		this.activityId = activityId;
	}

	public String getMallId() {
		return this.mallId;
	}
	public void setMallId(String mallId) {
		this.mallId = mallId;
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

	public String getPrizeId() {
		return this.prizeId;
	}
	public void setPrizeId(String prizeId) {
		this.prizeId = prizeId;
	}

	public String getSource() {
		return this.source;
	}
	public void setSource(String source) {
		this.source = source;
	}

	public String getUserId() {
		return this.userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}

}
