package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 电子签服务商单笔使用咨询
 *
 * @author auto create
 * @since 1.0, 2026-11-11 09:48:01
 */
public class AlipayCommerceCareerOpenbaseEsignConsultModel extends AlipayObject {

	private static final long serialVersionUID = 6343688154195977321L;

	/**
	 * 电子签服务商与晓叶平台约定的能力编码
	 */
	@ApiField("ability_code")
	private String abilityCode;

	/**
	 * 晓叶商户企业编号
	 */
	@ApiField("enterprise_no")
	private String enterpriseNo;

	/**
	 * 核销金额，非自主定价的禁止传入，单位元，币种人名币
	 */
	@ApiField("estimated_price")
	private String estimatedPrice;

	/**
	 * 商户单据号
	 */
	@ApiField("out_biz_no")
	private String outBizNo;

	/**
	 * 使用时间，精确到秒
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
