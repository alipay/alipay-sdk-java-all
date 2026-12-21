package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.financialnet.auth.financialinsthit.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-18 17:03:01
 */
public class AlipayFinancialnetAuthFinancialinsthitQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 5735635354137413359L;

	/** 
	 * true表示命中了7加4类机构名单，false表示未命中
	 */
	@ApiField("hit_financial_inst")
	private Boolean hitFinancialInst;

	/** 
	 * 如果是泛金融机构，则会继续判断是否命中7+4类机构，无论是否命中都会返回机构类型
如果不是泛金融机构，则这个字段为空
	 */
	@ApiField("inst_type")
	private String instType;

	public void setHitFinancialInst(Boolean hitFinancialInst) {
		this.hitFinancialInst = hitFinancialInst;
	}
	public Boolean getHitFinancialInst( ) {
		return this.hitFinancialInst;
	}

	public void setInstType(String instType) {
		this.instType = instType;
	}
	public String getInstType( ) {
		return this.instType;
	}

}
