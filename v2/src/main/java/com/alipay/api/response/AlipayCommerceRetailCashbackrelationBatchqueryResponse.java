package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.ProductRelationDTO;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.retail.cashbackrelation.batchquery response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-06 16:56:26
 */
public class AlipayCommerceRetailCashbackrelationBatchqueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 8534214896415936327L;

	/** 
	 * null
	 */
	@ApiListField("product_relation_list")
	@ApiField("product_relation_d_t_o")
	private List<ProductRelationDTO> productRelationList;

	/** 
	 * 总条数
	 */
	@ApiField("total_num")
	private Long totalNum;

	public void setProductRelationList(List<ProductRelationDTO> productRelationList) {
		this.productRelationList = productRelationList;
	}
	public List<ProductRelationDTO> getProductRelationList( ) {
		return this.productRelationList;
	}

	public void setTotalNum(Long totalNum) {
		this.totalNum = totalNum;
	}
	public Long getTotalNum( ) {
		return this.totalNum;
	}

}
