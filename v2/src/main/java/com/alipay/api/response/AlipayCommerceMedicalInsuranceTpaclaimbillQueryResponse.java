package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.domain.CbClaimBill;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.medical.insurance.tpaclaimbill.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-10-29 20:49:59
 */
public class AlipayCommerceMedicalInsuranceTpaclaimbillQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 4723816934846882691L;

	/** 
	 * 理赔款账单列表
	 */
	@ApiField("claim_bill_list")
	private CbClaimBill claimBillList;

	/** 
	 * 当前页码
	 */
	@ApiField("current_page")
	private Long currentPage;

	/** 
	 * 本次查询结果的总条目数
	 */
	@ApiField("total_count")
	private Long totalCount;

	/** 
	 * 查询结果的总页数
	 */
	@ApiField("total_page")
	private Long totalPage;

	public void setClaimBillList(CbClaimBill claimBillList) {
		this.claimBillList = claimBillList;
	}
	public CbClaimBill getClaimBillList( ) {
		return this.claimBillList;
	}

	public void setCurrentPage(Long currentPage) {
		this.currentPage = currentPage;
	}
	public Long getCurrentPage( ) {
		return this.currentPage;
	}

	public void setTotalCount(Long totalCount) {
		this.totalCount = totalCount;
	}
	public Long getTotalCount( ) {
		return this.totalCount;
	}

	public void setTotalPage(Long totalPage) {
		this.totalPage = totalPage;
	}
	public Long getTotalPage( ) {
		return this.totalPage;
	}

}
