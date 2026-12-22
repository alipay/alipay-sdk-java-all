package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-12-17 15:23:07
 */
public class CareerOpenBasePrecisionLeadBatchDetail extends AlipayObject {

	private static final long serialVersionUID = 8681791457366576597L;

	/**
	 * 平台岗位 ID，用于定位本次打标或去标的岗位。
	 */
	@ApiField("job_id")
	private String jobId;

	/**
	 * 客户生成的全局唯一外部业务明细号。
	 */
	@ApiField("out_biz_no")
	private String outBizNo;

	/**
	 * 配额业务单号。打标时，传入则使用指定配额单，省略则优先使用当前客户有效且有可用额度的配额单中结束时间最早的一单。去标时，传入则校验与岗位当前绑定的配额单是否一致，省略时按当前岗位已绑定的配额单去标，额度返还原配额单。
	 */
	@ApiField("quota_no")
	private String quotaNo;

	public String getJobId() {
		return this.jobId;
	}
	public void setJobId(String jobId) {
		this.jobId = jobId;
	}

	public String getOutBizNo() {
		return this.outBizNo;
	}
	public void setOutBizNo(String outBizNo) {
		this.outBizNo = outBizNo;
	}

	public String getQuotaNo() {
		return this.quotaNo;
	}
	public void setQuotaNo(String quotaNo) {
		this.quotaNo = quotaNo;
	}

}
