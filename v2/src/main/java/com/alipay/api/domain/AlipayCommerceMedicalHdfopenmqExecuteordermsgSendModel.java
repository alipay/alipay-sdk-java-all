package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 好大夫执行单消息变更
 *
 * @author auto create
 * @since 1.0, 2026-11-17 14:44:05
 */
public class AlipayCommerceMedicalHdfopenmqExecuteordermsgSendModel extends AlipayObject {

	private static final long serialVersionUID = 6341751189867512324L;

	/**
	 * 好大夫变更消息体
	 */
	@ApiField("hdfbody")
	private String hdfbody;

	public String getHdfbody() {
		return this.hdfbody;
	}
	public void setHdfbody(String hdfbody) {
		this.hdfbody = hdfbody;
	}

}
