package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.CompanyRefinedOilRuleQueryOpenItem;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.ec.industryinvoice.oilconfig.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-16 13:43:01
 */
public class AlipayCommerceEcIndustryinvoiceOilconfigQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 2249671459256665227L;

	/** 
	 * 当前页实际返回的规则条数，无记录时为0。
	 */
	@ApiField("curr_page_size")
	private Long currPageSize;

	/** 
	 * 当前页码，从1开始。
	 */
	@ApiField("page_num")
	private Long pageNum;

	/** 
	 * 本次查询的每页条数。
	 */
	@ApiField("page_size")
	private Long pageSize;

	/** 
	 * 查询到的成品油库存配置规则列表，无数据时返回空列表
	 */
	@ApiListField("rule_list")
	@ApiField("company_refined_oil_rule_query_open_item")
	private List<CompanyRefinedOilRuleQueryOpenItem> ruleList;

	/** 
	 * 企业纳税人识别号
	 */
	@ApiField("tax_no")
	private String taxNo;

	/** 
	 * 符合查询条件的规则总数。
	 */
	@ApiField("total_size")
	private Long totalSize;

	public void setCurrPageSize(Long currPageSize) {
		this.currPageSize = currPageSize;
	}
	public Long getCurrPageSize( ) {
		return this.currPageSize;
	}

	public void setPageNum(Long pageNum) {
		this.pageNum = pageNum;
	}
	public Long getPageNum( ) {
		return this.pageNum;
	}

	public void setPageSize(Long pageSize) {
		this.pageSize = pageSize;
	}
	public Long getPageSize( ) {
		return this.pageSize;
	}

	public void setRuleList(List<CompanyRefinedOilRuleQueryOpenItem> ruleList) {
		this.ruleList = ruleList;
	}
	public List<CompanyRefinedOilRuleQueryOpenItem> getRuleList( ) {
		return this.ruleList;
	}

	public void setTaxNo(String taxNo) {
		this.taxNo = taxNo;
	}
	public String getTaxNo( ) {
		return this.taxNo;
	}

	public void setTotalSize(Long totalSize) {
		this.totalSize = totalSize;
	}
	public Long getTotalSize( ) {
		return this.totalSize;
	}

}
