package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 按服务商和医院维度返回的就诊卡、费别及监护人配置。
 *
 * @author auto create
 * @since 1.0, 2026-11-20 18:44:54
 */
public class HisMemberCardConfDTO extends AlipayObject {

	private static final long serialVersionUID = 3163493426886185246L;

	/**
	 * 是否需要费别：1-需要，0-不需要；未命中配置时返回0。
	 */
	@ApiField("need_fee_type")
	private String needFeeType;

	/**
	 * 是否需要监护人信息：1-需要，0-不需要；未命中配置时返回0。
	 */
	@ApiField("need_guardian_info")
	private String needGuardianInfo;

	/**
	 * 是否需要查询就诊卡：1-需要，0-不需要；未命中配置时返回0。
	 */
	@ApiField("neeed_his_member_card")
	private String neeedHisMemberCard;

	public String getNeedFeeType() {
		return this.needFeeType;
	}
	public void setNeedFeeType(String needFeeType) {
		this.needFeeType = needFeeType;
	}

	public String getNeedGuardianInfo() {
		return this.needGuardianInfo;
	}
	public void setNeedGuardianInfo(String needGuardianInfo) {
		this.needGuardianInfo = needGuardianInfo;
	}

	public String getNeeedHisMemberCard() {
		return this.neeedHisMemberCard;
	}
	public void setNeeedHisMemberCard(String neeedHisMemberCard) {
		this.neeedHisMemberCard = neeedHisMemberCard;
	}

}
