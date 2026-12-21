package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 查询是否是命中的7加4类泛金融机构
 *
 * @author auto create
 * @since 1.0, 2026-12-18 16:57:27
 */
public class AlipayFinancialnetAuthFinancialinsthitQueryModel extends AlipayObject {

	private static final long serialVersionUID = 7697374343449862676L;

	/**
	 * 根据该传入的机构全称，查询是否是命中了7+4类泛金融机构名单
	 */
	@ApiField("inst_name")
	private String instName;

	public String getInstName() {
		return this.instName;
	}
	public void setInstName(String instName) {
		this.instName = instName;
	}

}
