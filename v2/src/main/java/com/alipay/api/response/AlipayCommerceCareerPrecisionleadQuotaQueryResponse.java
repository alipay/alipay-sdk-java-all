package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.CareeropenbasePrecisionLeadQuotaDetail;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.career.precisionlead.quota.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-16 11:18:05
 */
public class AlipayCommerceCareerPrecisionleadQuotaQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 2349145653394599458L;

	/** 
	 * 当前商户所有有效配额下仍可打标的岗位数量，等于总额度减去已占用额度，单位为个。
	 */
	@ApiField("available_quota")
	private Long availableQuota;

	/** 
	 * null
	 */
	@ApiListField("quota_details")
	@ApiField("careeropenbase_precision_lead_quota_detail")
	private List<CareeropenbasePrecisionLeadQuotaDetail> quotaDetails;

	/** 
	 * 当前商户所有有效配额可为岗位提供的打标名额总数，单位为个。
	 */
	@ApiField("total_quota")
	private Long totalQuota;

	/** 
	 * 当前商户不可用的配额总量。待生效配额单按配置的总额度计入，已失效配额单按失效前的总额度计入，单位为个。没有待生效或已失效配额单时返回 0。
	 */
	@ApiField("unavailable_quota")
	private Long unavailableQuota;

	/** 
	 * 当前商户所有有效配额已确认占用和执行中已预占的岗位名额总数，单位为个。排队或等待审核的明细尚不占用额度。
	 */
	@ApiField("used_quota")
	private Long usedQuota;

	public void setAvailableQuota(Long availableQuota) {
		this.availableQuota = availableQuota;
	}
	public Long getAvailableQuota( ) {
		return this.availableQuota;
	}

	public void setQuotaDetails(List<CareeropenbasePrecisionLeadQuotaDetail> quotaDetails) {
		this.quotaDetails = quotaDetails;
	}
	public List<CareeropenbasePrecisionLeadQuotaDetail> getQuotaDetails( ) {
		return this.quotaDetails;
	}

	public void setTotalQuota(Long totalQuota) {
		this.totalQuota = totalQuota;
	}
	public Long getTotalQuota( ) {
		return this.totalQuota;
	}

	public void setUnavailableQuota(Long unavailableQuota) {
		this.unavailableQuota = unavailableQuota;
	}
	public Long getUnavailableQuota( ) {
		return this.unavailableQuota;
	}

	public void setUsedQuota(Long usedQuota) {
		this.usedQuota = usedQuota;
	}
	public Long getUsedQuota( ) {
		return this.usedQuota;
	}

}
