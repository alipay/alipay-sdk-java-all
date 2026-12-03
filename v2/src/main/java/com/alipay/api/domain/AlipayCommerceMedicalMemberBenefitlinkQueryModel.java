package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 查询权益跳转链接
 *
 * @author auto create
 * @since 1.0, 2026-11-25 15:06:37
 */
public class AlipayCommerceMedicalMemberBenefitlinkQueryModel extends AlipayObject {

	private static final long serialVersionUID = 2111249891922396625L;

	/**
	 * 权益编码
	 */
	@ApiField("benefit_code")
	private String benefitCode;

	/**
	 * 上游服务通过该参数传递当前用户会员卡对应渠道，拿到后根据该渠道查询匹配到用户对应的开卡信息
	 */
	@ApiField("biz_identity")
	private String bizIdentity;

	/**
	 * 用于标记支付宝用户在应用下的唯一标识
	 */
	@ApiField("open_id")
	private String openId;

	public String getBenefitCode() {
		return this.benefitCode;
	}
	public void setBenefitCode(String benefitCode) {
		this.benefitCode = benefitCode;
	}

	public String getBizIdentity() {
		return this.bizIdentity;
	}
	public void setBizIdentity(String bizIdentity) {
		this.bizIdentity = bizIdentity;
	}

	public String getOpenId() {
		return this.openId;
	}
	public void setOpenId(String openId) {
		this.openId = openId;
	}

}
