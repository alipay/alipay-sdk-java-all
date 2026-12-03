package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.UserRef;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.medical.serviceuser.user.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-04 14:32:57
 */
public class AlipayCommerceMedicalServiceuserUserQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 2458668532251371347L;

	/** 
	 * null
	 */
	@ApiListField("user_ref_list")
	@ApiField("user_ref")
	private List<UserRef> userRefList;

	public void setUserRefList(List<UserRef> userRefList) {
		this.userRefList = userRefList;
	}
	public List<UserRef> getUserRefList( ) {
		return this.userRefList;
	}

}
