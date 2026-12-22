package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.CashbackCategoryDTO;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.retail.cashbackcategory.batchquery response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-09 17:03:02
 */
public class AlipayCommerceRetailCashbackcategoryBatchqueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 2169171133627628933L;

	/** 
	 * null
	 */
	@ApiListField("category_list")
	@ApiField("cashback_category_d_t_o")
	private List<CashbackCategoryDTO> categoryList;

	/** 
	 * 总数量条数
	 */
	@ApiField("total_num")
	private Long totalNum;

	public void setCategoryList(List<CashbackCategoryDTO> categoryList) {
		this.categoryList = categoryList;
	}
	public List<CashbackCategoryDTO> getCategoryList( ) {
		return this.categoryList;
	}

	public void setTotalNum(Long totalNum) {
		this.totalNum = totalNum;
	}
	public Long getTotalNum( ) {
		return this.totalNum;
	}

}
