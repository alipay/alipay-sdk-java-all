package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.medical.register.browserecord.create response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-18 15:15:32
 */
public class AlipayCommerceMedicalRegisterBrowserecordCreateResponse extends AlipayResponse {

	private static final long serialVersionUID = 5123994892254173619L;

	/** 
	 * 挂号浏览记录新增返回属性
	 */
	@ApiField("res_prop")
	private String resProp;

	public void setResProp(String resProp) {
		this.resProp = resProp;
	}
	public String getResProp( ) {
		return this.resProp;
	}

}
