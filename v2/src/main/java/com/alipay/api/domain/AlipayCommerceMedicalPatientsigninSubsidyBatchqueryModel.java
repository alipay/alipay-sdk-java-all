package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 好大夫医带患报到补贴明细查询接口
 *
 * @author auto create
 * @since 1.0, 2026-11-27 17:33:02
 */
public class AlipayCommerceMedicalPatientsigninSubsidyBatchqueryModel extends AlipayObject {

	private static final long serialVersionUID = 2382823458169579532L;

	/**
	 * null
	 */
	@ApiListField("signinid_list")
	@ApiField("string")
	private List<String> signinidList;

	public List<String> getSigninidList() {
		return this.signinidList;
	}
	public void setSigninidList(List<String> signinidList) {
		this.signinidList = signinidList;
	}

}
