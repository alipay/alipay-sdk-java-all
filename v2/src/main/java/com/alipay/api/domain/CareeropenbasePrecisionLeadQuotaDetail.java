package com.alipay.api.domain;

import java.util.Date;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-12-16 11:18:05
 */
public class CareeropenbasePrecisionLeadQuotaDetail extends AlipayObject {

	private static final long serialVersionUID = 6234843156745391685L;

	/**
	 * 当前配额仍可用于打标的岗位数量，等于岗位总数减去已占用额度，单位为个。
	 */
	@ApiField("available")
	private Long available;

	/**
	 * 配额结束日当天的 23:59:59。使用北京时间，格式为 yyyy-MM-dd HH:mm:ss。
	 */
	@ApiField("end_time")
	private Date endTime;

	/**
	 * 晓叶开放平台交易单号
	 */
	@ApiField("merchant_order_no")
	private String merchantOrderNo;

	/**
	 * 当前配额配置的配额业务单号。
	 */
	@ApiField("quota_no")
	private String quotaNo;

	/**
	 * 当前配额单的状态。VALID 表示有效，EXPIRED 表示已到期，DISABLED 表示已停用，PENDING_ACTIVATION 表示待生效。
	 */
	@ApiField("quota_status")
	private String quotaStatus;

	/**
	 * 配额开始生效的时刻，包含该时刻。使用北京时间，格式为 yyyy-MM-dd HH:mm:ss。
	 */
	@ApiField("start_time")
	private Date startTime;

	/**
	 * 当前配额允许打标的岗位总数，单位为个。配额单失效时，total 返回该单失效前的总额度，used 和 available 均返回 0。
	 */
	@ApiField("total")
	private Long total;

	/**
	 * 当前配额已确认占用和执行中已预占的岗位名额总数，单位为个。排队或等待审核的明细尚不占用额度。
	 */
	@ApiField("used")
	private Long used;

	public Long getAvailable() {
		return this.available;
	}
	public void setAvailable(Long available) {
		this.available = available;
	}

	public Date getEndTime() {
		return this.endTime;
	}
	public void setEndTime(Date endTime) {
		this.endTime = endTime;
	}

	public String getMerchantOrderNo() {
		return this.merchantOrderNo;
	}
	public void setMerchantOrderNo(String merchantOrderNo) {
		this.merchantOrderNo = merchantOrderNo;
	}

	public String getQuotaNo() {
		return this.quotaNo;
	}
	public void setQuotaNo(String quotaNo) {
		this.quotaNo = quotaNo;
	}

	public String getQuotaStatus() {
		return this.quotaStatus;
	}
	public void setQuotaStatus(String quotaStatus) {
		this.quotaStatus = quotaStatus;
	}

	public Date getStartTime() {
		return this.startTime;
	}
	public void setStartTime(Date startTime) {
		this.startTime = startTime;
	}

	public Long getTotal() {
		return this.total;
	}
	public void setTotal(Long total) {
		this.total = total;
	}

	public Long getUsed() {
		return this.used;
	}
	public void setUsed(Long used) {
		this.used = used;
	}

}
