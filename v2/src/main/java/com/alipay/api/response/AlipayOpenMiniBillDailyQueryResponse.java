package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.CertBillDetail;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.open.mini.bill.daily.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-01 13:52:59
 */
public class AlipayOpenMiniBillDailyQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 6529412172151166179L;

	/** 
	 * 当前页码
	 */
	@ApiField("page_num")
	private Long pageNum;

	/** 
	 * 当前页大小
	 */
	@ApiField("page_size")
	private Long pageSize;

	/** 
	 * 查询返回的账单
	 */
	@ApiListField("response")
	@ApiField("cert_bill_detail")
	private List<CertBillDetail> response;

	/** 
	 * 总数
	 */
	@ApiField("total")
	private Long total;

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

	public void setResponse(List<CertBillDetail> response) {
		this.response = response;
	}
	public List<CertBillDetail> getResponse( ) {
		return this.response;
	}

	public void setTotal(Long total) {
		this.total = total;
	}
	public Long getTotal( ) {
		return this.total;
	}

}
