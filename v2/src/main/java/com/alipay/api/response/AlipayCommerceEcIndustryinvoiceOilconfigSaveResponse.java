package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.CompanyRefinedOilRuleItem;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.ec.industryinvoice.oilconfig.save response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-16 13:48:02
 */
public class AlipayCommerceEcIndustryinvoiceOilconfigSaveResponse extends AlipayResponse {

	private static final long serialVersionUID = 8767374426439194445L;

	/** 
	 * 本次新增或修改后保存的成品油库存规则列表，按请求顺序返回，仅包含税收分类编码和批量下载量。
	 */
	@ApiListField("rule_list")
	@ApiField("company_refined_oil_rule_item")
	private List<CompanyRefinedOilRuleItem> ruleList;

	public void setRuleList(List<CompanyRefinedOilRuleItem> ruleList) {
		this.ruleList = ruleList;
	}
	public List<CompanyRefinedOilRuleItem> getRuleList( ) {
		return this.ruleList;
	}

}
