package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 电子签服务商核销上报
 *
 * @author auto create
 * @since 1.0, 2026-11-11 09:48:01
 */
public class AlipayCommerceCareerOpenbaseEsignUseModel extends AlipayObject {

	private static final long serialVersionUID = 2689374672939863558L;

	/**
	 * 电子签服务商与晓叶开放平台约定的能力编码
	 */
	@ApiField("ability_code")
	private String abilityCode;

	/**
	 * 晓叶平台入驻商户的企业唯一身份标识
	 */
	@ApiField("enterprise_no")
	private String enterpriseNo;

	/**
	 * 本次核销金额。当核销金额由电子签确定时必填，走平台协议价则不能填写。单位元，2位小数
	 */
	@ApiField("estimated_price")
	private String estimatedPrice;

	/**
	 * 电子签服务商的唯一单据号
	 */
	@ApiField("out_biz_no")
	private String outBizNo;

	/**
	 * 能力使用时间，精确到秒
	 */
	@ApiField("use_time")
	private String useTime;

	public String getAbilityCode() {
		return this.abilityCode;
	}
	public void setAbilityCode(String abilityCode) {
		this.abilityCode = abilityCode;
	}

	public String getEnterpriseNo() {
		return this.enterpriseNo;
	}
	public void setEnterpriseNo(String enterpriseNo) {
		this.enterpriseNo = enterpriseNo;
	}

	public String getEstimatedPrice() {
		return this.estimatedPrice;
	}
	public void setEstimatedPrice(String estimatedPrice) {
		this.estimatedPrice = estimatedPrice;
	}

	public String getOutBizNo() {
		return this.outBizNo;
	}
	public void setOutBizNo(String outBizNo) {
		this.outBizNo = outBizNo;
	}

	public String getUseTime() {
		return this.useTime;
	}
	public void setUseTime(String useTime) {
		this.useTime = useTime;
	}

}
