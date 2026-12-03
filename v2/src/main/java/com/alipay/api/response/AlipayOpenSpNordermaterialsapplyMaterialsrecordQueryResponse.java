package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.open.sp.nordermaterialsapply.materialsrecord.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-23 14:47:57
 */
public class AlipayOpenSpNordermaterialsapplyMaterialsrecordQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 3328376331857427773L;

	/** 
	 * 门店提报失败原因，仅当leads_status为REJECTED或FAILED时返回，其他状态为空
	 */
	@ApiField("leads_fail_reason")
	private String leadsFailReason;

	/** 
	 * 门店提报状态
	 */
	@ApiField("leads_status")
	private String leadsStatus;

	/** 
	 * 铺设记录ID
	 */
	@ApiField("record_id")
	private String recordId;

	/** 
	 * 驳回原因
	 */
	@ApiField("reject_reason")
	private String rejectReason;

	/** 
	 * 剩余可重试次数
	 */
	@ApiField("remain_retry_count")
	private Long remainRetryCount;

	/** 
	 * 门店业务ID
	 */
	@ApiField("shop_biz_id")
	private String shopBizId;

	/** 
	 * 仅表示视频审核结果，不含门店提报状态
	 */
	@ApiField("status")
	private String status;

	public void setLeadsFailReason(String leadsFailReason) {
		this.leadsFailReason = leadsFailReason;
	}
	public String getLeadsFailReason( ) {
		return this.leadsFailReason;
	}

	public void setLeadsStatus(String leadsStatus) {
		this.leadsStatus = leadsStatus;
	}
	public String getLeadsStatus( ) {
		return this.leadsStatus;
	}

	public void setRecordId(String recordId) {
		this.recordId = recordId;
	}
	public String getRecordId( ) {
		return this.recordId;
	}

	public void setRejectReason(String rejectReason) {
		this.rejectReason = rejectReason;
	}
	public String getRejectReason( ) {
		return this.rejectReason;
	}

	public void setRemainRetryCount(Long remainRetryCount) {
		this.remainRetryCount = remainRetryCount;
	}
	public Long getRemainRetryCount( ) {
		return this.remainRetryCount;
	}

	public void setShopBizId(String shopBizId) {
		this.shopBizId = shopBizId;
	}
	public String getShopBizId( ) {
		return this.shopBizId;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	public String getStatus( ) {
		return this.status;
	}

}
