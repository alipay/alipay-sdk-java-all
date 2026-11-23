package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.domain.RegisterSymptomTreeVO;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.medical.register.symptom.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-18 15:14:49
 */
public class AlipayCommerceMedicalRegisterSymptomQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 3685671976676487477L;

	/** 
	 * 症状名称查询模板
	 */
	@ApiField("query")
	private String query;

	/** 
	 * 行业症状搜索返回属性
	 */
	@ApiField("res_prop")
	private String resProp;

	/** 
	 * 症状树
	 */
	@ApiField("symp_tree")
	private RegisterSymptomTreeVO sympTree;

	public void setQuery(String query) {
		this.query = query;
	}
	public String getQuery( ) {
		return this.query;
	}

	public void setResProp(String resProp) {
		this.resProp = resProp;
	}
	public String getResProp( ) {
		return this.resProp;
	}

	public void setSympTree(RegisterSymptomTreeVO sympTree) {
		this.sympTree = sympTree;
	}
	public RegisterSymptomTreeVO getSympTree( ) {
		return this.sympTree;
	}

}
