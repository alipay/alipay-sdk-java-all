package com.alipay.api.domain;

import java.util.Date;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-12-17 15:08:05
 */
public class CareerOpenBasePrecisionLeadBatchDetailResult extends AlipayObject {

	private static final long serialVersionUID = 2767335112435673785L;

	/**
	 * 单条岗位明细的业务处理摘要，例如打标成功或岗位不符合准入条件。
	 */
	@ApiField("desc_msg")
	private String descMsg;

	/**
	 * 本条岗位明细的打标或去标处理状态。尚未完成的明细返回 PROCESSING。
	 */
	@ApiField("detail_status")
	private String detailStatus;

	/**
	 * 本次操作对应的支付宝岗位 ID。
	 */
	@ApiField("job_id")
	private String jobId;

	/**
	 * 晓叶开放平台交易单号
	 */
	@ApiField("merchant_order_no")
	private String merchantOrderNo;

	/**
	 * 客户提交的外部业务明细号，用于关联原批次请求的逐岗明细。
	 */
	@ApiField("out_biz_no")
	private String outBizNo;

	/**
	 * 本条岗位明细完成处理的时间。未完成时为空。时间格式为 yyyy-MM-dd HH:mm:ss，使用北京时间。
	 */
	@ApiField("process_time")
	private Date processTime;

	/**
	 * 明细成功时返回实际操作的配额业务单号。打标回显实际占用的配额单，去标回显实际返还额度的原配额单。
	 */
	@ApiField("quota_no")
	private String quotaNo;

	/**
	 * 查询时该岗位是否已打标。Y 表示已打标，N 表示未打标。状态无法确认时不返回。
	 */
	@ApiField("tagged")
	private String tagged;

	public String getDescMsg() {
		return this.descMsg;
	}
	public void setDescMsg(String descMsg) {
		this.descMsg = descMsg;
	}

	public String getDetailStatus() {
		return this.detailStatus;
	}
	public void setDetailStatus(String detailStatus) {
		this.detailStatus = detailStatus;
	}

	public String getJobId() {
		return this.jobId;
	}
	public void setJobId(String jobId) {
		this.jobId = jobId;
	}

	public String getMerchantOrderNo() {
		return this.merchantOrderNo;
	}
	public void setMerchantOrderNo(String merchantOrderNo) {
		this.merchantOrderNo = merchantOrderNo;
	}

	public String getOutBizNo() {
		return this.outBizNo;
	}
	public void setOutBizNo(String outBizNo) {
		this.outBizNo = outBizNo;
	}

	public Date getProcessTime() {
		return this.processTime;
	}
	public void setProcessTime(Date processTime) {
		this.processTime = processTime;
	}

	public String getQuotaNo() {
		return this.quotaNo;
	}
	public void setQuotaNo(String quotaNo) {
		this.quotaNo = quotaNo;
	}

	public String getTagged() {
		return this.tagged;
	}
	public void setTagged(String tagged) {
		this.tagged = tagged;
	}

}
