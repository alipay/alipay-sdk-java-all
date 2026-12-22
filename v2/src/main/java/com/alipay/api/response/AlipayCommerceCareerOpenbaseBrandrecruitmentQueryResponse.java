package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.CareerOpenBaseBrandRecruitmentApplyInfo;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.career.openbase.brandrecruitment.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-10 14:33:04
 */
public class AlipayCommerceCareerOpenbaseBrandrecruitmentQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 5772935983859367585L;

	/** 
	 * null
	 */
	@ApiListField("apply_list")
	@ApiField("career_open_base_brand_recruitment_apply_info")
	private List<CareerOpenBaseBrandRecruitmentApplyInfo> applyList;

	/** 
	 * 本次查询的页码。
	 */
	@ApiField("page_no")
	private Long pageNo;

	/** 
	 * 本次查询的每页条数。
	 */
	@ApiField("page_size")
	private Long pageSize;

	/** 
	 * 当前APPID授权范围内，符合全部筛选条件的报名总数。
	 */
	@ApiField("total")
	private Long total;

	public void setApplyList(List<CareerOpenBaseBrandRecruitmentApplyInfo> applyList) {
		this.applyList = applyList;
	}
	public List<CareerOpenBaseBrandRecruitmentApplyInfo> getApplyList( ) {
		return this.applyList;
	}

	public void setPageNo(Long pageNo) {
		this.pageNo = pageNo;
	}
	public Long getPageNo( ) {
		return this.pageNo;
	}

	public void setPageSize(Long pageSize) {
		this.pageSize = pageSize;
	}
	public Long getPageSize( ) {
		return this.pageSize;
	}

	public void setTotal(Long total) {
		this.total = total;
	}
	public Long getTotal( ) {
		return this.total;
	}

}
