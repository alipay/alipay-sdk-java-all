package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-12-11 13:55:34
 */
public class PointStoreMall extends AlipayObject {

	private static final long serialVersionUID = 4775843394157653966L;

	/**
	 * PENDING待确认、APPROVED已确认、REJECTED已驳回。
	 */
	@ApiField("confirm_status")
	private String confirmStatus;

	/**
	 * 商户确认的毫秒时间戳；待确认时不返回。
	 */
	@ApiField("confirmed_at")
	private Long confirmedAt;

	/**
	 * 请求且已授权的商场ID。
	 */
	@ApiField("mall_id")
	private String mallId;

	/**
	 * 商户驳回原因；未驳回时不返回。
	 */
	@ApiField("reject_reason")
	private String rejectReason;

	public String getConfirmStatus() {
		return this.confirmStatus;
	}
	public void setConfirmStatus(String confirmStatus) {
		this.confirmStatus = confirmStatus;
	}

	public Long getConfirmedAt() {
		return this.confirmedAt;
	}
	public void setConfirmedAt(Long confirmedAt) {
		this.confirmedAt = confirmedAt;
	}

	public String getMallId() {
		return this.mallId;
	}
	public void setMallId(String mallId) {
		this.mallId = mallId;
	}

	public String getRejectReason() {
		return this.rejectReason;
	}
	public void setRejectReason(String rejectReason) {
		this.rejectReason = rejectReason;
	}

}
