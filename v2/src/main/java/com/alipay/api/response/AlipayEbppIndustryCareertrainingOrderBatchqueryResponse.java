package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.OrderOpenItemVO;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.ebpp.industry.careertraining.order.batchquery response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-17 15:44:50
 */
public class AlipayEbppIndustryCareertrainingOrderBatchqueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 6781217711269412812L;

	/** 
	 * null
	 */
	@ApiListField("list")
	@ApiField("order_open_item_v_o")
	private List<OrderOpenItemVO> list;

	/** 
	 * 总数量（个）
	 */
	@ApiField("total")
	private Long total;

	public void setList(List<OrderOpenItemVO> list) {
		this.list = list;
	}
	public List<OrderOpenItemVO> getList( ) {
		return this.list;
	}

	public void setTotal(Long total) {
		this.total = total;
	}
	public Long getTotal( ) {
		return this.total;
	}

}
