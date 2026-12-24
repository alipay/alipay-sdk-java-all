package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.medical.afusignin.hmuser.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-23 16:47:58
 */
public class AlipayCommerceMedicalAfusigninHmuserQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 5271279478792752675L;

	/** 
	 * null
	 */
	@ApiListField("user_ids")
	@ApiField("string")
	private List<String> userIds;

	public void setUserIds(List<String> userIds) {
		this.userIds = userIds;
	}
	public List<String> getUserIds( ) {
		return this.userIds;
	}

}
