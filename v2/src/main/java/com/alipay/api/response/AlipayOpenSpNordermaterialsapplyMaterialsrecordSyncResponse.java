package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.open.sp.nordermaterialsapply.materialsrecord.sync response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-23 14:47:58
 */
public class AlipayOpenSpNordermaterialsapplyMaterialsrecordSyncResponse extends AlipayResponse {

	private static final long serialVersionUID = 5357177285446288874L;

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
	 * 仅status=REJECTED时返回视频驳回原因，其他状态为空
	 */
	@ApiField("reject_reason")
	private String rejectReason;

	/** 
	 * 门店维度剩余覆盖次数 = 配置额度 ? 门店累计接受覆盖次数，最小为 0；首次回传为满额，接受新视频覆盖时减 1，新增物料不减少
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
