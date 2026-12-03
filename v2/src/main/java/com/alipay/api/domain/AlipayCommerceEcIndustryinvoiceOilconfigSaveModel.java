package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 成品油库存规则批量修改
 *
 * @author auto create
 * @since 1.0, 2026-11-16 13:45:35
 */
public class AlipayCommerceEcIndustryinvoiceOilconfigSaveModel extends AlipayObject {

	private static final long serialVersionUID = 6328489455911167666L;

	/**
	 * 本次保存的成品油库存规则列表，单次1至200条。按税编新增或修改，不接收配置ID；同一次请求中的税编不能重复。
	 */
	@ApiListField("rule_list")
	@ApiField("company_refined_oil_rule_item")
	private List<CompanyRefinedOilRuleItem> ruleList;

	/**
	 * 已授权企业的纳税人识别号，须与网关授权商户对应
	 */
	@ApiField("tax_no")
	private String taxNo;

	public List<CompanyRefinedOilRuleItem> getRuleList() {
		return this.ruleList;
	}
	public void setRuleList(List<CompanyRefinedOilRuleItem> ruleList) {
		this.ruleList = ruleList;
	}

	public String getTaxNo() {
		return this.taxNo;
	}
	public void setTaxNo(String taxNo) {
		this.taxNo = taxNo;
	}

}
