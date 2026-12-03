package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 人群匹配
 *
 * @author auto create
 * @since 1.0, 2026-11-27 14:58:01
 */
public class AlipayCommerceMedicalMeduserCrowdMatchModel extends AlipayObject {

	private static final long serialVersionUID = 4277672342484589792L;

	/**
	 * 好大夫查询黑名单用户账号
	 */
	@ApiField("account")
	private String account;

	/**
	 * null
	 */
	@ApiListField("crowd_codes")
	@ApiField("string")
	private List<String> crowdCodes;

	/**
	 * 风控场景码
	 */
	@ApiField("scene_code")
	private String sceneCode;

	public String getAccount() {
		return this.account;
	}
	public void setAccount(String account) {
		this.account = account;
	}

	public List<String> getCrowdCodes() {
		return this.crowdCodes;
	}
	public void setCrowdCodes(List<String> crowdCodes) {
		this.crowdCodes = crowdCodes;
	}

	public String getSceneCode() {
		return this.sceneCode;
	}
	public void setSceneCode(String sceneCode) {
		this.sceneCode = sceneCode;
	}

}
