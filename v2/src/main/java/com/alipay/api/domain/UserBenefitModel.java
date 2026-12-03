package com.alipay.api.domain;

import java.util.Date;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 用户乘车码权益模型
 *
 * @author auto create
 * @since 1.0, 2026-11-25 15:30:47
 */
public class UserBenefitModel extends AlipayObject {

	private static final long serialVersionUID = 7563731728414834645L;

	/**
	 * 生效起始时间
	 */
	@ApiField("effective_time")
	private Date effectiveTime;

	/**
	 * 表示某个权益（如证件、权益、协议等）失效/过期的截止时间点。
	 */
	@ApiField("expire_time")
	private Date expireTime;

	/**
	 * 权益状态值
	 */
	@ApiField("identification_status")
	private String identificationStatus;

	/**
	 * 用户乘车码权益类型
	 */
	@ApiField("identification_type")
	private String identificationType;

	public Date getEffectiveTime() {
		return this.effectiveTime;
	}
	public void setEffectiveTime(Date effectiveTime) {
		this.effectiveTime = effectiveTime;
	}

	public Date getExpireTime() {
		return this.expireTime;
	}
	public void setExpireTime(Date expireTime) {
		this.expireTime = expireTime;
	}

	public String getIdentificationStatus() {
		return this.identificationStatus;
	}
	public void setIdentificationStatus(String identificationStatus) {
		this.identificationStatus = identificationStatus;
	}

	public String getIdentificationType() {
		return this.identificationType;
	}
	public void setIdentificationType(String identificationType) {
		this.identificationType = identificationType;
	}

}
