package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 服务商代商户SKILL提交审核
 *
 * @author auto create
 * @since 1.0, 2026-11-17 10:57:58
 */
public class AlipayOpenSpSkillAuditSubmitModel extends AlipayObject {

	private static final long serialVersionUID = 6338211157229259245L;

	/**
	 * SKILL能力编码code
	 */
	@ApiField("ability_code")
	private String abilityCode;

	/**
	 * 评测集
	 */
	@ApiField("eval_info")
	private EvalInfo evalInfo;

	public String getAbilityCode() {
		return this.abilityCode;
	}
	public void setAbilityCode(String abilityCode) {
		this.abilityCode = abilityCode;
	}

	public EvalInfo getEvalInfo() {
		return this.evalInfo;
	}
	public void setEvalInfo(EvalInfo evalInfo) {
		this.evalInfo = evalInfo;
	}

}
